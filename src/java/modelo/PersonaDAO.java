package modelo;

import config.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    public List<Persona> listar() {
        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Persona p = new Persona();
                 p.setId(rs.getInt("id_usuario"));
                    p.setNombre(rs.getString("nombre"));
                    p.setApellidos(rs.getString("apellidos"));
                    p.setTipoDocumento(rs.getString("tip_docum"));
                    p.setNumeroDocumento(rs.getString("num_docum"));
                    p.setCelular(rs.getString("num_celular"));
                    p.setCorreoElectronico(rs.getString("correo_elect"));
                    p.setCiudad(rs.getString("ciudad"));                 
                    p.setDireccion(rs.getString("direccion"));
                lista.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Persona obtenerPorId(int id) {
        Persona p = null;
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = new Persona();
                    p.setId(rs.getInt("id_usuario"));
                    p.setNombre(rs.getString("nombre"));
                    p.setApellidos(rs.getString("apellidos"));
                    p.setTipoDocumento(rs.getString("tip_docum"));
                    p.setNumeroDocumento(rs.getString("num_docum"));
                    p.setCelular(rs.getString("num_celular"));
                    p.setCorreoElectronico(rs.getString("correo_elect"));
                    p.setCiudad(rs.getString("ciudad"));                 
                    p.setDireccion(rs.getString("direccion"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    public boolean insertar(Persona p) {
        String sql = "INSERT INTO usuario(nombre, apellidos, tip_docum, num_docum, num_celular, correo_elect, ciudad, direccion) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellidos());
            ps.setString(3, p.getTipoDocumento());
            ps.setString(4, p.getNumeroDocumento());
            ps.setString(5, p.getCelular());
            ps.setString(6, p.getCorreoElectronico());
            ps.setString(7, p.getCiudad());
            ps.setString(8, p.getDireccion());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean actualizar(Persona p) {
        String sql = "UPDATE usuario SET nombre=?, apellidos=?, tip_docum=?, num_docum=?, " +
                     "num_celular=?, correo_elect=?, ciudad=?, direccion=? WHERE id_usuario=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellidos());
            ps.setString(3, p.getTipoDocumento());
            ps.setString(4, p.getNumeroDocumento());
            ps.setString(5, p.getCelular());
            ps.setString(6, p.getCorreoElectronico());
            ps.setString(7, p.getCiudad());
            ps.setString(8, p.getDireccion());
            ps.setInt(9, p.getId());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
   }
}
