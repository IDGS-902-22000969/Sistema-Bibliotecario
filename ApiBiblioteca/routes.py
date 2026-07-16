from flask import Blueprint, request, jsonify
import json
import os

api = Blueprint("api", __name__)

ARCHIVO = "libros.json"


# ==========================
# Leer libros del archivo JSON
# ==========================
def cargar_libros():
    if not os.path.exists(ARCHIVO):
        with open(ARCHIVO, "w", encoding="utf-8") as archivo:
            json.dump([], archivo, indent=4)

    with open(ARCHIVO, "r", encoding="utf-8") as archivo:
        return json.load(archivo)


# ==========================
# Guardar libros en el archivo JSON
# ==========================
def guardar_libros(libros):
    with open(ARCHIVO, "w", encoding="utf-8") as archivo:
        json.dump(libros, archivo, indent=4, ensure_ascii=False)


# ==========================
# GET - Obtener todos los libros
# ==========================
@api.route("/libros", methods=["GET"])
def get_libros():
    return jsonify(cargar_libros())


# ==========================
# GET - Obtener un libro por ID
# ==========================
@api.route("/libros/<int:id>", methods=["GET"])
def get_libro(id):

    libros = cargar_libros()

    for libro in libros:
        if libro["id"] == id:
            return jsonify(libro)

    return jsonify({"mensaje": "Libro no encontrado"}), 404


# ==========================
# POST - Agregar un libro
# ==========================
@api.route("/libros", methods=["POST"])
def post_libro():

    libros = cargar_libros()
    datos = request.get_json()

    nuevo_libro = {
        "id": max([libro["id"] for libro in libros], default=0) + 1,
        "titulo": datos["titulo"],
        "autor": datos["autor"],
        "editorial": datos["editorial"],
        "anio": datos["anio"]
    }

    libros.append(nuevo_libro)

    guardar_libros(libros)

    return jsonify({
        "mensaje": "Libro agregado correctamente",
        "libro": nuevo_libro
    }), 201


# ==========================
# PUT - Actualizar un libro
# ==========================
@api.route("/libros/<int:id>", methods=["PUT"])
def put_libro(id):

    libros = cargar_libros()
    datos = request.get_json()

    for libro in libros:

        if libro["id"] == id:

            libro["titulo"] = datos.get("titulo", libro["titulo"])
            libro["autor"] = datos.get("autor", libro["autor"])
            libro["editorial"] = datos.get("editorial", libro["editorial"])
            libro["anio"] = datos.get("anio", libro["anio"])

            guardar_libros(libros)

            return jsonify({
                "mensaje": "Libro actualizado correctamente",
                "libro": libro
            })

    return jsonify({"mensaje": "Libro no encontrado"}), 404


# ==========================
# DELETE - Eliminar un libro
# ==========================
@api.route("/libros/<int:id>", methods=["DELETE"])
def delete_libro(id):

    libros = cargar_libros()

    for libro in libros:

        if libro["id"] == id:

            libros.remove(libro)

            guardar_libros(libros)

            return jsonify({
                "mensaje": "Libro eliminado correctamente"
            })

    return jsonify({"mensaje": "Libro no encontrado"}), 404