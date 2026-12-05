from pydantic_settings import BaseSettings, SettingsConfigDict


class Settings(BaseSettings):
    db_host: str
    db_user: str
    db_pass: str
    db_name: str

    kafka_bootstrap_servers: str

    model_config = SettingsConfigDict(env_file=".env")


settings = Settings()
