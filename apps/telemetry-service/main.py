import contextlib
from collections.abc import AsyncIterator

from fastapi import FastAPI

from db.connection import database
from events.listener import run_listeners
from ext.lifespan import Lifespans
from routers import telemetry


@contextlib.asynccontextmanager
async def db_lifespan(app_: FastAPI) -> AsyncIterator[None]:
    yield
    await database.dispose()


@contextlib.asynccontextmanager
async def listeners_lifespan(app_: FastAPI) -> AsyncIterator[None]:
    run_listeners()
    yield


app = FastAPI(lifespan=Lifespans([db_lifespan, listeners_lifespan]))

app.include_router(telemetry.router)
