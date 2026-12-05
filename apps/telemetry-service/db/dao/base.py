import logging

from sqlalchemy import text

logger = logging.getLogger(__name__)


class BaseDAO:

    def __init__(self, db, table, key_field_name):
        self.db = db
        self.table = table
        self.key_field_name = key_field_name

    async def _fetchone(self, query: str, params: dict = None) -> dict | None:
        async with self.db.connect() as conn:
            result = await conn.execute(text(query), params)
            obj = result.fetchone()
            return obj._asdict() if obj else None

    async def _fetchall(self, query: str, params: dict = None) -> list[dict]:
        async with self.db.connect() as conn:
            result = await conn.execute(text(query), params)
            return [r._asdict() for r in result.fetchall()]

    async def _execute(self, stmt: str, params: dict = None) -> int:
        async with self.db.connect() as conn:
            result = await conn.execute(text(stmt), params)
            await conn.commit()
            return result.rowcount

    async def count(self) -> int:
        query = f"""
            SELECT count(*) as row_count
            FROM {self.table}"""
        row = await self._fetchone(query)
        return row["row_count"]

    async def find_by_id(self, entity_id: int) -> dict | None:
        query = f"""
            SELECT *
            FROM {self.table}
            WHERE {self.key_field_name} = :{self.key_field_name}"""
        return await self._fetchone(query, {f"{self.key_field_name}": entity_id})

    async def find_all(self) -> list[dict]:
        query = f"""
            SELECT *
            FROM {self.table}"""
        return await self._fetchall(query)

    async def add(self, params: dict, skip_on_conflict=False) -> int:
        pk_name = f"{self.table}_id"
        fields = params.keys()
        placeholders = map(lambda field: f":{field}", fields)
        stmt = f"INSERT INTO {self.table} ({', '.join(fields)}) VALUES ({', '.join(placeholders)})"
        if skip_on_conflict:
            stmt += f" ON CONFLICT ({next(iter(fields))}) DO NOTHING"
        stmt += f" RETURNING {pk_name}"

        async with self.db.connect() as conn:
            result = await conn.execute(text(stmt), params)
            await conn.commit()
            entity = result.fetchone()._asdict()
            return entity[pk_name]

    async def update(self, entity_id: int, params: dict) -> int:
        assignments = map(lambda field: f"{field}=:{field}", params.keys())
        stmt = f"UPDATE {self.table} SET {','.join(assignments)} WHERE {self.key_field_name} = :{self.key_field_name}"
        params[f"{self.key_field_name}"] = entity_id
        return await self._execute(stmt, params)

    async def delete(self, entity_id: int):
        await self._execute(f"DELETE FROM {self.table} WHERE {self.key_field_name} = :{self.key_field_name}",
                            {f"{self.key_field_name}": entity_id})

    @staticmethod
    def _cut_value(value: str, limit: int) -> str:
        return value[:limit] if value and len(value) > limit else value
