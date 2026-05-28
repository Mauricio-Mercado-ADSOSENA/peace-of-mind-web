package controlador;

import modelo.Usuario;
import modelo.UsuarioDAO;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UsuarioServlet")

public class UsuarioServlet extends HttpServlet {

    UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override

    protected void doPost(

            HttpServletRequest request,

            HttpServletResponse response

    )

            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion != null &&
                accion.equals("actualizar")) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            String nombre = request.getParameter("nombre");

            String correo = request.getParameter("correo");

            String telefono = request.getParameter("telefono");

            String direccion = request.getParameter("direccion");

            Usuario usuario = new Usuario();

            usuario.setId(id);

            usuario.setNombre(nombre);

            usuario.setCorreo(correo);

            usuario.setTelefono(telefono);

            usuario.setDireccion(direccion);

            usuarioDAO.actualizarUsuario(usuario);

            response.sendRedirect(
                    "UsuarioServlet");

        } else {

            String nombre = request.getParameter("nombre");

            String correo = request.getParameter("correo");

            String telefono = request.getParameter("telefono");

            String direccion = request.getParameter("direccion");

            Usuario usuario = new Usuario();

            usuario.setNombre(nombre);

            usuario.setCorreo(correo);

            usuario.setTelefono(telefono);

            usuario.setDireccion(direccion);

            usuarioDAO.insertarUsuario(usuario);

            response.sendRedirect(
                    "UsuarioServlet");
        }
    }

    @Override

    protected void doGet(

            HttpServletRequest request,

            HttpServletResponse response

    )

            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion != null &&
                accion.equals("eliminar")) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            usuarioDAO.eliminarUsuario(id);

            response.sendRedirect(
                    "UsuarioServlet");

        }

        else if (accion != null &&
                accion.equals("editar")) {

            int id = Integer.parseInt(
                    request.getParameter("id"));

            Usuario usuario = usuarioDAO.buscarUsuarioPorId(id);

            request.setAttribute(
                    "usuario",
                    usuario);

            request.getRequestDispatcher(
                    "/editarUsuario.jsp").forward(request, response);
        }

        else {

            List<Usuario> listaUsuarios = usuarioDAO.listarUsuarios();

            request.setAttribute(
                    "listaUsuarios",
                    listaUsuarios);

            request.getRequestDispatcher(
                    "/listarUsuarios.jsp").forward(request, response);
        }
    }
}