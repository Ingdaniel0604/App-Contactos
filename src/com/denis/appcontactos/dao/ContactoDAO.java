package com.denis.appcontactos.dao;

/**
 *
 * @author denis
 */
import com.denis.appcontactos.conexion.ConexionBaseDatos;
import com.miproyecto.contactos.model.Contacto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactoDAO {

    public void insertarContacto(Contacto c) {
        String sql = "INSERT INTO contactos (Nombre, Direccion, correo, Telefono, Celular) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBaseDatos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDireccion());
            ps.setString(3, c.getCorreo());
            ps.setInt(4, c.getTelefono());
            ps.setInt(5, c.getCelular());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al insertar contacto: " + e.getMessage());
        }
    }

    public void actualizarContacto(Contacto c) {
        String sql = "UPDATE contactos SET Nombre=?, Direccion=?, correo=?, Telefono=?, Celular=? WHERE idContacto=?";
        try (Connection conn = ConexionBaseDatos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getDireccion());
            ps.setString(3, c.getCorreo());
            ps.setInt(4, c.getTelefono());
            ps.setInt(5, c.getCelular());
            ps.setInt(6, c.getIdContacto());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al actualizar contacto: " + e.getMessage());
        }
    }

    public void eliminarContacto(int idContacto) {
        String sql = "DELETE FROM contactos WHERE idContacto=?";
        try (Connection conn = ConexionBaseDatos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idContacto);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error al eliminar contacto: " + e.getMessage());
        }
    }

    public List<Contacto> listarContactos() {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM contactos";

        try (Connection conn = ConexionBaseDatos.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Contacto c = new Contacto();
                c.setIdContacto(rs.getInt("idContacto"));
                c.setNombre(rs.getString("Nombre"));
                c.setDireccion(rs.getString("Direccion"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getInt("Telefono"));
                c.setCelular(rs.getInt("Celular"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar contactos: " + e.getMessage());
        }
        return lista;
    }

    // ================== MÉTODO BUSCAR ==================
    public List<Contacto> buscarContactos(String criterio) {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT * FROM contactos WHERE Nombre LIKE ? OR correo LIKE ?";

        try (Connection conn = ConexionBaseDatos.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + criterio + "%");
            ps.setString(2, "%" + criterio + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Contacto c = new Contacto();
                c.setIdContacto(rs.getInt("idContacto"));
                c.setNombre(rs.getString("Nombre"));
                c.setDireccion(rs.getString("Direccion"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getInt("Telefono"));
                c.setCelular(rs.getInt("Celular"));
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar contactos: " + e.getMessage());
        }
        return lista;
    }
}