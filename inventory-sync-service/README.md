# inventory-sync-service

Pulls stock levels from the warehouse API every five minutes and publishes
deltas to the storefront. Metrics go through the shared Northwind telemetry
client, which is served from the internal package index.

```sh
pip install -r requirements.txt
flask --app inventory_sync.app run
```
