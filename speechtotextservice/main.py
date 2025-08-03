import json
import whisper
from kafka import KafkaConsumer, KafkaProducer
from pydantic import BaseModel
from minio import Minio
import tempfile
import shutil
import os

# 🔹 Конфигурация Kafka
KAFKA_BROKER = "localhost:9092"
KAFKA_INPUT_TOPIC = "speechTopic"
KAFKA_OUTPUT_TOPIC = "speechToTextTopic"

# 🔹 Конфигурация MinIO
MINIO_ENDPOINT = "localhost:9000"
MINIO_ACCESS_KEY = "minio"
MINIO_SECRET_KEY = "minio123"
MINIO_BUCKET = "my-bucket"

# 🔹 Настройка Kafka Producer
producer = KafkaProducer(
    bootstrap_servers=KAFKA_BROKER,
    value_serializer=lambda v: json.dumps(v, ensure_ascii=False).encode("utf-8"),
)

# 🔹 Настройка Kafka Consumer
consumer = KafkaConsumer(
    KAFKA_INPUT_TOPIC,
    bootstrap_servers=KAFKA_BROKER,
    group_id="speech_transcription_group",
    auto_offset_reset="earliest",
    enable_auto_commit=True,
    value_deserializer=lambda m: json.loads(m.decode("utf-8")),
)

# 🔹 Подключение к MinIO
minio_client = Minio(
    MINIO_ENDPOINT,
    access_key=MINIO_ACCESS_KEY,
    secret_key=MINIO_SECRET_KEY,
    secure=False,  # Укажи True, если MinIO работает через HTTPS
)

# 🔹 Модели данных
class InputMessage(BaseModel):
    callName: str
    managerId: str

class OutputMessage(BaseModel):
    callName: str
    text: str  # Диалог
    managerCode: str

# 🔹 Whisper
model = whisper.load_model("small")

# 🔹 Функция скачивания аудиофайла из MinIO
def download_audio(file_name: str) -> str:
    """Ищет аудиофайл в папке audio_files и возвращает его абсолютный путь."""
    # Формируем полный путь к файлу
    file_path = os.path.abspath(os.path.join("audio_files", file_name))

    # Проверяем существование файла
    if not os.path.exists(file_path):
        raise FileNotFoundError(f"Аудиофайл {file_name} не найден в папке audio_files")

    # Проверяем, что это файл (а не директория)
    if not os.path.isfile(file_path):
        raise IsADirectoryError(f"{file_path} является директорией")

    return file_path

# 🔹 Функция обработки аудио
def process_audio(audio_path):
    return model.transcribe(audio_path)["text"]

# 🔹 Функция для копирования файла в директорию для обработки
def copy_file_for_processing(original_path, processing_directory):
    # Получаем имя файла
    file_name = os.path.basename(original_path)

    # Устанавливаем путь для копии файла
    processing_path = os.path.join(processing_directory, file_name)

    # Копируем файл в новый путь
    with open(original_path, 'rb') as src_file:
        with open(processing_path, 'wb') as dst_file:
            shutil.copyfileobj(src_file, dst_file)

    return processing_path

# 🔹 Обработка сообщений Kafka
def process_message(message: dict):
    input_data = InputMessage(**message)

    print(f"📥 Обрабатываем аудиофайл: {input_data.callName}")

    try:
        # 🔹 Скачиваем аудиофайл
        local_audio_path = download_audio(input_data.callName)
        print(f"✅ Файл скачан: {local_audio_path}")

        # 🔹 Копируем файл для обработки, чтобы не блокировать оригинал
        processing_directory = "temp_processing"
        os.makedirs(processing_directory, exist_ok=True)
        copied_audio_path = copy_file_for_processing(local_audio_path, processing_directory)
        print(f"✅ Копия файла для обработки: {copied_audio_path}")

        # 🔹 Преобразуем в текст
        transcribed_text = process_audio(copied_audio_path)
        print(f"📝 Распознанный текст: {transcribed_text}")

        # 🔹 Формируем и отправляем результат в Kafka
        output_data = OutputMessage(
            callName=input_data.callName,
            text=transcribed_text,
            managerCode=input_data.managerId
        )

        producer.send(KAFKA_OUTPUT_TOPIC, output_data.dict())
        print(f"🚀 Отправлено в Kafka: {output_data}")

    except Exception as e:
        print(f"❌ Ошибка обработки файла {input_data.callName}: {e}")


# 🔹 Основной цикл чтения из Kafka
print("📡 Ожидание сообщений...")
for msg in consumer:
    print(f"📥 Получено сообщение: {msg.value}")
    process_message(msg.value)