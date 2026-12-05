import json

from aiokafka import AIOKafkaProducer

from config import settings


def serialize_to_json(value):
    return json.dumps(value).encode()


async def send(topic: str, msg: list):
    try:
        producer = AIOKafkaProducer(
            bootstrap_servers=settings.kafka_bootstrap_servers
        )
        await producer.start()

        try:
            await producer.send_and_wait(topic, serialize_to_json(msg))
        finally:
            await producer.stop()
    except Exception as err:
        print(f"Kafka error: {err}")


async def request_telemetry(device_id: int):
    await send("telemetry.commands", [{
        "deviceId": device_id,
    }])
