import asyncio
import json

from aiokafka import AIOKafkaConsumer

from config import settings
from db.connection import database
from db.dao import TelemetryDAO

telemetry_dao = TelemetryDAO(database)


def deserialize_json(msg):
    to_load = msg.value.decode("utf-8")
    return json.loads(to_load)


async def handle_device_status(msg):
    device_status = deserialize_json(msg)
    await telemetry_dao.add_device_telemetry(
        device_status.get("deviceId"),
        device_status.get("status"),
        device_status.get("value")
    )


async def consume(topic: str, handler):
    consumer = AIOKafkaConsumer(
        topic,
        bootstrap_servers=settings.kafka_bootstrap_servers,
    )

    try:
        await consumer.start()
    except Exception as err:
        print(f"Kafka error: {err}")
        return

    try:
        async for msg in consumer:
            await handler(msg)
    finally:
        await consumer.stop()


def run_listeners():
    asyncio.create_task(consume("telemetry.device.status", handle_device_status))
