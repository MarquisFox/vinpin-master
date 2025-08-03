from kafka import KafkaConsumer, KafkaProducer
from dostoevsky.tokenization import RegexTokenizer
from dostoevsky.models import FastTextSocialNetworkModel
from pydantic import BaseModel
import json

class MessageDTO(BaseModel):
    callName: str
    text: str
    managerCode: str

# Настройки Kafka
KAFKA_BROKER = 'localhost:9092'
INPUT_TOPIC = 'speechToTextTopic'
OUTPUT_TOPIC = 'tonalityTopic'

# Инициализация анализатора тональности
tokenizer = RegexTokenizer()
FastTextSocialNetworkModel.MODEL_PATH = 'fasttext-social-network-model.bin'
model = FastTextSocialNetworkModel(tokenizer=tokenizer)

# Создаём Kafka consumer
consumer = KafkaConsumer(
    INPUT_TOPIC,
    bootstrap_servers=KAFKA_BROKER,
    group_id="tonality_group",
    auto_offset_reset='earliest',
    enable_auto_commit=True,
    value_deserializer=lambda x: x.decode('utf-8')
)

# Создаём Kafka producer
producer = KafkaProducer(
    bootstrap_servers=KAFKA_BROKER,
    value_serializer=lambda x: json.dumps(x).encode('utf-8')
)

print(f'Listening for messages on {INPUT_TOPIC}...')

for message in consumer:
    # Десериализуем сообщение в DTO
    message_data = json.loads(message.value)
    dto = MessageDTO(**message_data)

    # Извлекаем текст из DTO
    text = dto.text
    print(f"Received: {text}")

    # Анализируем тональность
    result = model.predict([text], k=1)
    sentiment = list(result[0].keys())[0]  # Берём первое предсказание

    # Создаем новый объект для отправки
    output_message = {
        'callName': dto.callName,  # Используем callName из DTO
        'tonality': sentiment
    }

    # Отправляем результат в Kafka
    producer.send(OUTPUT_TOPIC, value=output_message)
    print(f"Sentiment: {sentiment}, Sent to {OUTPUT_TOPIC}")
