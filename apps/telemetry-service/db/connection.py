from sqlalchemy.ext.asyncio import create_async_engine

from config import settings

database = create_async_engine(
    url=f"postgresql+asyncpg://{settings.db_user}:{settings.db_pass}@{settings.db_host}/{settings.db_name}",
    echo=True
)
