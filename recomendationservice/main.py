import json
from kafka import KafkaConsumer, KafkaProducer
from pydantic import BaseModel
from gigachat import GigaChat

# 🔹 Конфигурация Kafka
KAFKA_BROKER = "localhost:9092"
KAFKA_INPUT_TOPIC = "speechToTextTopic"
KAFKA_OUTPUT_TOPIC = "recommendationTopic"

# 🔹 Подключение к GigaChat
api_key = "ZGI1MTAxZDctZWQ1ZC00ODNmLWFmNTAtNDhhOGNiNWNmNjkzOjlmMDQxNzYzLTk0MTAtNDFkOS04YzRmLWY0MDgxNDdjNjZlOQ=="  # Вставь свой API-ключ
client = GigaChat(credentials=api_key, verify_ssl_certs=False)

# 🔹 Настройка Kafka Producer
producer = KafkaProducer(
    bootstrap_servers=KAFKA_BROKER,
    value_serializer=lambda v: json.dumps(v, ensure_ascii=False).encode("utf-8"),
)

# 🔹 Настройка Kafka Consumer
consumer = KafkaConsumer(
    KAFKA_INPUT_TOPIC,
    bootstrap_servers=KAFKA_BROKER,
    group_id="competence_group",
    auto_offset_reset="earliest",
    enable_auto_commit=True,
    value_deserializer=lambda m: json.loads(m.decode("utf-8")),
)
# 🔹 Модель результата для отправки в Kafka
class RecommendationResult(BaseModel):
    callName: str
    completed: dict
    notCompleted: dict
    penaltyPoints: dict
    recommendations: dict

# 🔹 Модель входящего сообщения
class InputMessage(BaseModel):
    callName: str
    text: str  # Диалог
    managerCode: str

# 🔹 Чек-лист критериев оценки
CHECKLIST = """
1. Уточнил имя клиента (3 балла)
2. Назвал свое имя и компанию (3 балла)
3. Уточнил сферу деятельности клиента (3 балла)
4. Выявил ЛПР и ЛВПР (3 балла)
5. Озвучил информационные поводы (2 балла)
...
"""

# 🔹 Функция обработки сообщений
def process_message(message: dict):
    input_data = InputMessage(**message)

    # 🔹 Формируем промпт для GigaChat
    prompt = f"""
Проанализируй следующий диалог менеджера с клиентом и оцени его соответствие чек-листу.  
Определи, какие пункты выполнены, а какие нет. Если пункт не выполнен, укажи штрафные баллы.  
Дай конкретные рекомендации по улучшению.  

### Диалог:  
{input_data.text}

### Чек-лист критериев оценки:  
{CHECKLIST}

Твой ответ должен быть в строгом формате JSON:
{{
  "completed": {{"1": true, "4": false}},
  "notCompleted": {{"5": false}},
  "penaltyPoints": {{"4": 3, "5": 2}},
  "recommendations": {{"4": "", "5": ""}}
}}
Ответ должен содержать только JSON без дополнительных комментариев.
"""

    # 🔹 Отправляем запрос в GigaChat
    response = client.chat(prompt)

    if response and response.choices:
        raw_content = response.choices[0].message.content.strip()

        # Убираем возможную обертку ```json
        if raw_content.startswith("```json"):
            raw_content = raw_content[7:].strip()
        if raw_content.endswith("```"):
            raw_content = raw_content[:-3].strip()

        try:
            # 🔹 Парсим JSON
            parsed_content = json.loads(raw_content)

            # 🔹 Формируем ответ в нужном формате
            result = RecommendationResult(
                callName=input_data.callName,
                completed=parsed_content.get("completed", {}),
                notCompleted=parsed_content.get("notCompleted", {}),
                penaltyPoints=parsed_content.get("penaltyPoints", {}),
                recommendations=parsed_content.get("recommendations", {}),
            )

            # 🔹 Отправляем в Kafka
            producer.send(KAFKA_OUTPUT_TOPIC, result.dict())
            print(f"✅ Отправлено в Kafka: {result.dict()}")

        except json.JSONDecodeError as e:
            print("❌ Ошибка парсинга JSON:", e)
            print("Сырой ответ:", raw_content)
    else:
        print("❌ Ошибка: пустой или некорректный ответ от GigaChat.")


# 🔹 Основной цикл чтения из Kafka
print("📡 Ожидание сообщений...")
for msg in consumer:
    print(f"📥 Получено сообщение: {msg.value}")
    process_message(msg.value)