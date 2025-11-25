package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import bd.Conexion;
import model.Socio;

public class SocioDAO {
    
public boolean crear(Socio s) {
        String sql = "INSERT INTO socios(nombre, apellido, dni, telefono) VALUES (?, ?, ?, ?)";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getApellido());
            ps.setString(3, s.getDni());
            ps.setString(4, s.getTelefono());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) s.setId(rs.getInt(1));
            }
            return true;
        } catch (SQLException e) {
            System.out.println("Error crear socio: " + e.getMessage());
            return false;
        }
    }

    public Socio buscarPorDni(String dni) {
        String sql = "SELECT * FROM socios WHERE dni = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Socio(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("dni"), rs.getString("telefono"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error buscar socio: " + e.getMessage());
        }
        return null;
    }

    public List<Socio> listar() {
        List<Socio> lista = new ArrayList<>();
        String sql = "SELECT * FROM socios";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Socio(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellido"), rs.getString("dni"), rs.getString("telefono")));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar socios: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Socio s) {
        String sql = "UPDATE socios SET nombre=?, apellido=?, dni=?, telefono=? WHERE id=?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, s.getNombre());
            ps.setString(2, s.getApellido());
            ps.setString(3, s.getDni());
            ps.setString(4, s.getTelefono());
            ps.setInt(5, s.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar socio: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM socios WHERE id = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminar socio: " + e.getMessage());
            return false;
        }
    }

}