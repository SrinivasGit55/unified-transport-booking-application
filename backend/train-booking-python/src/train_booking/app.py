import os
from flask import Flask, jsonify, request
from flask_sqlalchemy import SQLAlchemy
from sqlalchemy import text
from .service import create_demo_booking, validate_booking

db = SQLAlchemy()


def create_app(test_config=None):
    app = Flask(__name__)
    app.config["SQLALCHEMY_DATABASE_URI"] = os.getenv("DATABASE_URL", "")
    app.config["SQLALCHEMY_TRACK_MODIFICATIONS"] = False
    app.config["DATABASE_ENABLED"] = bool(app.config["SQLALCHEMY_DATABASE_URI"])
    if test_config:
        app.config.update(test_config)
    if app.config.get("DATABASE_ENABLED"):
        db.init_app(app)

    @app.get("/health")
    def health():
        result = {"status": "UP", "service": "train-booking"}
        if app.config.get("DATABASE_ENABLED"):
            try:
                with db.engine.connect() as connection:
                    connection.execute(text("SELECT 1"))
                result["database"] = "UP"
            except Exception:
                return jsonify({"status": "DOWN", "database": "DOWN"}), 503
        else:
            result["database"] = "DISABLED"
        return jsonify(result)

    @app.get("/api/trains")
    def trains():
        return jsonify([
            {"id": "TRAIN-201", "source": "Nellore", "destination": "Chennai", "departure": "07:10"},
            {"id": "TRAIN-202", "source": "Vijayawada", "destination": "Hyderabad", "departure": "08:45"},
            {"id": "TRAIN-203", "source": "Chennai", "destination": "Bengaluru", "departure": "21:00"},
        ])

    @app.post("/api/bookings")
    def book():
        payload = request.get_json(silent=True)
        try:
            data = validate_booking(payload)
            if app.config.get("DATABASE_ENABLED"):
                from .models import TrainBooking
                record = TrainBooking(
                    customer_name=data["customer_name"], source=data["source"],
                    destination=data["destination"], journey_date=data["journey_date"],
                    seats=data["seats"], status="CONFIRMED"
                )
                db.session.add(record)
                db.session.commit()
                result = record.as_dict()
            else:
                result = create_demo_booking(payload)
            return jsonify(result), 201
        except ValueError as exc:
            return jsonify({"error": str(exc)}), 400

    return app
