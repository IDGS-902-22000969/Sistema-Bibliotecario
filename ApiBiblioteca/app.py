from flask import Flask, jsonify
from flask_cors import CORS
from routes import api

app = Flask(__name__)

CORS(app)

app.register_blueprint(api)


@app.route("/")
def inicio():
    return jsonify({
        "mensaje": "API Biblioteca funcionando correctamente"
    })


if __name__ == "__main__":
    app.run(
        host="0.0.0.0",
        port=5001,
        debug=True
    )