from database import get_connection

def obtener_libros():
    conn = get_connection()
    libros = conn.execute("SELECT * FROM libros").fetchall()
    conn.close()
    return [dict(libro) for libro in libros]

def obtener_libro(id):
    conn = get_connection()
    libro = conn.execute(
        "SELECT * FROM libros WHERE id=?",
        (id,)
    ).fetchone()
    conn.close()

    if libro:
        return dict(libro)
    return None

def agregar_libro(titulo, autor, editorial, anio):
    conn = get_connection()

    conn.execute(
        """
        INSERT INTO libros(titulo, autor, editorial, anio)
        VALUES (?, ?, ?, ?)
        """,
        (titulo, autor, editorial, anio)
    )

    conn.commit()
    conn.close()

def actualizar_libro(id, titulo, autor, editorial, anio):
    conn = get_connection()

    conn.execute(
        """
        UPDATE libros
        SET titulo=?, autor=?, editorial=?, anio=?
        WHERE id=?
        """,
        (titulo, autor, editorial, anio, id)
    )

    conn.commit()
    conn.close()

def eliminar_libro(id):
    conn = get_connection()

    conn.execute(
        "DELETE FROM libros WHERE id=?",
        (id,)
    )

    conn.commit()
    conn.close()