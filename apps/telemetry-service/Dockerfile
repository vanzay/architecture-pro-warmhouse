FROM python:3.15-slim AS deps

ENV PATH /venv/bin:$PATH

WORKDIR /app

RUN python -m venv /venv

COPY requirements.txt requirements.txt

RUN pip install -r requirements.txt


# --------------------------------------------------
FROM python:3.15-slim AS runner

ENV PATH /venv/bin:$PATH

WORKDIR /app

COPY --from=deps /venv /venv
COPY . .

EXPOSE 8082

CMD [ "uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8082" ]
