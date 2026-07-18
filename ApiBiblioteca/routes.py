from flask import Blueprint, request, jsonify
from database import get_connection


api = Blueprint("api", __name__)


# ==========================
# GET - Obtener todos los libros
# ==========================

@api.route("/libros", methods=["GET"])
def get_libros():

    conexion = get_connection()

    cursor = conexion.cursor(dictionary=True)

    cursor.execute(
        "SELECT * FROM libros"
    )

    libros = cursor.fetchall()


    cursor.close()
    conexion.close()


    return jsonify(libros)



# ==========================
# GET - Obtener libro por ID
# ==========================

@api.route("/libros/<int:id>", methods=["GET"])
def get_libro(id):

    conexion = get_connection()

    cursor = conexion.cursor(dictionary=True)


    cursor.execute(
        "SELECT * FROM libros WHERE id=%s",
        (id,)
    )


    libro = cursor.fetchone()


    cursor.close()
    conexion.close()


    if libro:

        return jsonify(libro)


    return jsonify({
        "mensaje":"Libro no encontrado"
    }),404




# ==========================
# POST - Agregar libro
# ==========================

@api.route("/libros", methods=["POST"])
def post_libro():


    datos = request.get_json()


    conexion = get_connection()

    cursor = conexion.cursor()



    sql = """
        INSERT INTO libros
        (titulo, autor, editorial, anio)
        VALUES (%s,%s,%s,%s)
    """



    valores = (

        datos["titulo"],

        datos["autor"],

        datos["editorial"],

        datos["anio"]

    )


    cursor.execute(sql,valores)

    conexion.commit()


    id_libro = cursor.lastrowid


    cursor.close()

    conexion.close()



    return jsonify({

        "mensaje":"Libro agregado correctamente",

        "id":id_libro

    }),201





# ==========================
# PUT - Actualizar libro
# ==========================

@api.route("/libros/<int:id>", methods=["PUT"])
def put_libro(id):


    datos = request.get_json()


    conexion = get_connection()

    cursor = conexion.cursor()



    sql = """

    UPDATE libros SET

    titulo=%s,

    autor=%s,

    editorial=%s,

    anio=%s

    WHERE id=%s

    """



    valores=(

        datos["titulo"],

        datos["autor"],

        datos["editorial"],

        datos["anio"],

        id

    )



    cursor.execute(sql,valores)


    conexion.commit()



    cursor.close()

    conexion.close()



    return jsonify({

        "mensaje":"Libro actualizado correctamente"

    })






# ==========================
# DELETE - Eliminar libro
# ==========================

@api.route("/libros/<int:id>", methods=["DELETE"])
def delete_libro(id):


    conexion = get_connection()

    cursor = conexion.cursor()



    cursor.execute(

        "DELETE FROM libros WHERE id=%s",

        (id,)

    )


    conexion.commit()


    cursor.close()

    conexion.close()



    return jsonify({

        "mensaje":"Libro eliminado correctamente"

    })