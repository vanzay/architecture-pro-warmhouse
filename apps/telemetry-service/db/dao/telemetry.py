from datetime import datetime, timezone

from db.dao.base import BaseDAO


class TelemetryDAO(BaseDAO):

    def __init__(self, db):
        super().__init__(db, "telemetry", "id")

    async def get_device_telemetry(self, device_id: int) -> list[dict]:
        query = """
                SELECT *
                FROM telemetry
                WHERE device_id = :device_id"""
        return await self._fetchall(query, {
            "device_id": device_id
        })

    async def add_device_telemetry(self, device_id: int, status: str, value: float) -> int:
        return await self.add({
            "device_id": device_id,
            "status": status,
            "value": value,
            "created_at": datetime.now(tz=timezone.utc)
        })
