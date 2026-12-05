from fastapi import APIRouter

from db.connection import database
from db.dao import TelemetryDAO

router = APIRouter()

telemetry_dao = TelemetryDAO(database)


@router.get("/device/{device_id}")
def get_device_telemetry(device_id: int):
    return telemetry_dao.get_device_telemetry(device_id)
