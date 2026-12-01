from typing import List

import requests
from dateutil import parser as dateparser
from pydantic import BaseModel

from inventory_sync.telemetry import emit_counter

WAREHOUSE_API = "https://warehouse.internal.example/api/v2"


class StockDelta(BaseModel):
    sku: str
    previous: int
    current: int
    observed_at: str


class SyncRun(BaseModel):
    warehouse: str
    deltas: List[StockDelta]


def fetch_levels(warehouse: str) -> dict:
    response = requests.get(f"{WAREHOUSE_API}/warehouses/{warehouse}/levels", timeout=10)
    response.raise_for_status()
    return response.json()


def run_sync(warehouse: str) -> SyncRun:
    payload = fetch_levels(warehouse)
    deltas = [
        StockDelta(
            sku=row["sku"],
            previous=row["previous"],
            current=row["current"],
            observed_at=dateparser.parse(row["observedAt"]).isoformat(),
        )
        for row in payload.get("rows", [])
        if row["previous"] != row["current"]
    ]
    emit_counter("inventory_sync.deltas", len(deltas), warehouse=warehouse)
    return SyncRun(warehouse=warehouse, deltas=deltas)
