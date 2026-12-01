from northwind_telemetry import Client

_client = Client(service="inventory-sync-service")


def emit_counter(name: str, value: int, **tags: str) -> None:
    _client.counter(name, value, tags=tags)
