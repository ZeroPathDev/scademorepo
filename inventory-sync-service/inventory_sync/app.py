from datetime import datetime, timezone

from flask import Flask, jsonify, request

from inventory_sync.sync import SyncRun, run_sync

app = Flask(__name__)


@app.get("/healthz")
def healthz():
    return jsonify({"status": "ok", "time": datetime.now(timezone.utc).isoformat()})


@app.post("/sync")
def sync():
    warehouse = request.args.get("warehouse", "main")
    result: SyncRun = run_sync(warehouse)
    return jsonify(result.dict()), 202
