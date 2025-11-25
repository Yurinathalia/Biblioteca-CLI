package dao;

import bd.Conexion;
import model.Prestamo;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO {

    //ps coneccion a la base de datos

    public boolean crear(Prestamo prestamo) { 
        String sql = "INSERT INTO prestamos(libro_isbn, socio_id, fecha_prestamo, fecha_devolucion_prevista, estado) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = Conexion.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, prestamo.getLibroIsbn()); // Usando 'prestamo' en lugar de 'p'
            ps.setInt(2, prestamo.getSocioId());
            ps.setDate(3, Date.valueOf(prestamo.getFechaPrestamo())); // Asumiendo LocalDate
            ps.setDate(4, Date.valueOf(prestamo.getfechaDevolucionPrevista())); 
            ps.setString(5, prestamo.getEstado());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next())
                    prestamo.setId(rs.getInt(1)); // Usando 'prestamo'
            }
            return true;
        } catch (SQLException e) {
            System.out.println("Error al crear préstamo: " + e.getMessage());
            return false;
        }
    }

    public boolean devolver(int prestamoId, LocalDate fechaDevolucion) {
        String sql = "UPDATE prestamos SET fecha_devolucion_real = ?, estado = 'DEVUELTO' WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(fechaDevolucion));
            ps.setInt(2, prestamoId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al devolver préstamo: " + e.getMessage());
            return false;
        }
    }

    public List<Prestamo> listarActivos() {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamos WHERE estado = 'PRESTADO'";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException e) {
            System.out.println("Error al listar préstamos: " + e.getMessage());
        }
        return lista;
    }

    public List<Prestamo> listarPorSocio(int socioId) {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamos WHERE socio_id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, socioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error listar por socio: " + e.getMessage());
        }
        return lista;
    }

    public Prestamo buscarPorId(int id) {
        String sql = "SELECT * FROM prestamos WHERE id = ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error buscar préstamo: " + e.getMessage());
        }
        return null;
    }

    private Prestamo mapear(ResultSet rs) throws SQLException {
        Prestamo prestamo = new Prestamo();
        prestamo.setId(rs.getInt("id"));
        prestamo.setLibroIsbn(rs.getString("libro_isbn"));
        prestamo.setSocioId(rs.getInt("socio_id"));
        prestamo.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
        prestamo.setFechaDevolucionPrevista(rs.getDate("fecha_devolucion_prevista").toLocalDate());
        Date date = rs.getDate("fecha_devolucion_real");
        if (date != null) prestamo.setFechaDevolucionReal(date.toLocalDate());
        prestamo.setEstado(rs.getString("estado"));
        return prestamo;
    }

    //rs es el lector de resultados de la base de datos

    //e.getMessage da el qué? del error
}
