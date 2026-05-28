package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    Connection conexion;

    public UsuarioDAO() {

        conexion = Conexion.conectar();
    }

    public boolean insertarUsuario(
            Usuario usuario) {

        String sql = "INSERT INTO usuarios(nombre, correo, telefono, direccion) VALUES (?, ?, ?, ?)";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(
                    1,
                    usuario.getNombre());

            ps.setString(
                    2,
                    usuario.getCorreo());

            ps.setString(
                    3,
                    usuario.getTelefono());

            ps.setString(
                    4,
                    usuario.getDireccion());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e);

            return false;
        }
    }

    public List<Usuario> listarUsuarios() {

        List<Usuario> listaUsuarios = new ArrayList<>();

        String sql = "SELECT * FROM usuarios";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setId(
                        rs.getInt("id"));

                usuario.setNombre(
                        rs.getString("nombre"));

                usuario.setCorreo(
                        rs.getString("correo"));

                usuario.setTelefono(
                        rs.getString("telefono"));

                usuario.setDireccion(
                        rs.getString("direccion"));

                listaUsuarios.add(usuario);
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        return listaUsuarios;
    }

    public boolean eliminarUsuario(int id) {

        String sql = "DELETE FROM usuarios WHERE id = ?";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e);

            return false;
        }
    }

    public Usuario buscarUsuarioPorId(int id) {

        Usuario usuario = new Usuario();

        String sql = "SELECT * FROM usuarios WHERE id = ?";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                usuario.setId(
                        rs.getInt("id"));

                usuario.setNombre(
                        rs.getString("nombre"));

                usuario.setCorreo(
                        rs.getString("correo"));

                usuario.setTelefono(
                        rs.getString("telefono"));

                usuario.setDireccion(
                        rs.getString("direccion"));
            }

        } catch (Exception e) {

            System.out.println(e);
        }

        return usuario;
    }

    public boolean actualizarUsuario(
            Usuario usuario) {

        String sql = "UPDATE usuarios SET nombre=?, correo=?, telefono=?, direccion=? WHERE id=?";

        try {

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(
                    1,
                    usuario.getNombre());

            ps.setString(
                    2,
                    usuario.getCorreo());

            ps.setString(
                    3,
                    usuario.getTelefono());

            ps.setString(
                    4,
                    usuario.getDireccion());

            ps.setInt(
                    5,
                    usuario.getId());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(e);

            return false;
        }
    }
}