<%@ page import="java.util.List" %>
<%@ page import="modelo.Usuario" %>

<!DOCTYPE html>

<html>
<head>

    <meta charset="UTF-8">

    <title>Lista Usuarios</title>

</head>

<body>

<h1>Usuarios Registrados</h1>

<table border="1">

    <tr>

        <th>ID</th>
        <th>Nombre</th>
        <th>Correo</th>
        <th>Telefono</th>
        <th>Direccion</th>
        <th>Acciones</th>

    </tr>

<%

List<Usuario> listaUsuarios =
    (List<Usuario>) request.getAttribute(
        "listaUsuarios"
    );

if (listaUsuarios != null) {

    for (Usuario usuario : listaUsuarios) {

%>

<tr>

    <td><%= usuario.getId() %></td>

    <td><%= usuario.getNombre() %></td>

    <td><%= usuario.getCorreo() %></td>

    <td><%= usuario.getTelefono() %></td>

    <td><%= usuario.getDireccion() %></td>
<td>

    <a href="UsuarioServlet?accion=eliminar&id=<%= usuario.getId() %>">

        Eliminar
        <br><br>

<a href="UsuarioServlet?accion=editar&id=<%= usuario.getId() %>">

    Editar

</a>

    </a>

</td>
</tr>

<%
    }
}
%>

</table>

<br>

<a href="index.jsp">
    Volver
</a>

</body>
</html>