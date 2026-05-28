<%@ page import="modelo.Usuario" %>

<%

Usuario usuario =
    (Usuario) request.getAttribute(
        "usuario"
    );

%>

<!DOCTYPE html>

<html>
<head>

    <meta charset="UTF-8">

    <title>Editar Usuario</title>

</head>

<body>

<h1>Editar Usuario</h1>

<form
    action="UsuarioServlet"
    method="post"
>

<input
    type="hidden"
    name="accion"
    value="actualizar"
>

<input
    type="hidden"
    name="id"
    value="<%= usuario.getId() %>"
>

<label>Nombre:</label>

<br>

<input
    type="text"
    name="nombre"
    value="<%= usuario.getNombre() %>"
>

<br><br>

<label>Correo:</label>

<br>

<input
    type="email"
    name="correo"
    value="<%= usuario.getCorreo() %>"
>

<br><br>

<label>Telefono:</label>

<br>

<input
    type="text"
    name="telefono"
    value="<%= usuario.getTelefono() %>"
>

<br><br>

<label>Direccion:</label>

<br>

<input
    type="text"
    name="direccion"
    value="<%= usuario.getDireccion() %>"
>

<br><br>

<button type="submit">

    Actualizar Usuario

</button>

</form>

</body>
</html>