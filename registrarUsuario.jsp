<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registrar Usuario</title>
</head>
<body>

<h1>Registro de Usuarios</h1>

<form action="UsuarioServlet" method="post">

    <label>Nombre:</label><br>
    <input type="text" name="nombre" required>

    <br><br>

    <label>Correo:</label><br>
    <input type="email" name="correo" required>

    <br><br>

    <label>Telefono:</label><br>
    <input type="text" name="telefono">

    <br><br>

    <label>Direccion:</label><br>
    <input type="text" name="direccion">

    <br><br>

    <button type="submit">
        Guardar Usuario
    </button>

</form>

<br>

<a href="index.jsp">
    Volver al inicio
</a>

</body>
</html>