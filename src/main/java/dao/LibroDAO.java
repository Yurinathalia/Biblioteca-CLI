package dao;

import bd.Conexion;
import model.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    //l = long
    
public boolean crear(Libro l) {
        String sql = "INSERT INTO libros(isbn, titulo, autor_id, ano_publicacion, cantidad_total, cantidad_disponible) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection Connection = Conexion.getConnection();
             PreparedStatement preparedStatement = Connection.prepareStatement(sql)) {
            preparedStatement.setString(1, l.getIsbn());
            preparedStatement.setString(2, l.getTitulo());
            if (l.getAutorId() == null) preparedStatement.setNull(3, Types.INTEGER); else preparedStatement.setInt(3, l.getAutorId());
            if (l.getAnoPublicacion() == null) preparedStatement.setNull(4, Types.INTEGER); else preparedStatement.setInt(4, l.getAnoPublicacion());
            preparedStatement.setInt(5, l.getCantidadTotal());
            preparedStatement.setInt(6, l.getCantidadDisponible());
            preparedStatement.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error crear libro: " + e.getMessage());
            return false;
        }
    }

    public Libro buscarPorIsbn(String isbn) {
        String sql = "SELECT * FROM libros WHERE isbn = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, isbn);
            try (ResultSet ResultSet = preparedStatement.executeQuery()) {
                if (ResultSet.next()) {
                    return mapear(ResultSet);
                    //mapear es = convertir una cosa en otra equivalente, normalmente trasladar datos de un formato a otro.
                }
            }
        } catch (SQLException e) {
            System.out.println("Error buscar libro: " + e.getMessage());
        }
        return null;
    }

     public List<Libro> buscarPorTitulo(String tituloParte) {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE titulo LIKE ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, "%" + tituloParte + "%");
            try (ResultSet ResultSet = preparedStatement.executeQuery()) {
                while (ResultSet.next()) lista.add(mapear(ResultSet));
            }
        } catch (SQLException e) {
            System.out.println("Error buscar por título: " + e.getMessage());
        }
        return lista;
    }

    public List<Libro> listar() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet ResultSet = preparedStatement.executeQuery()) {
            while (ResultSet.next()) lista.add(mapear(ResultSet));
        } catch (SQLException e) {
            System.out.println("Error listar libros: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Libro l) {
        String sql = "UPDATE libros SET titulo=?, autor_id=?, ano_publicacion=?, cantidad_total=?, cantidad_disponible=? WHERE isbn=?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, l.getTitulo());
            if (l.getAutorId() == null) preparedStatement.setNull(2, Types.INTEGER); else preparedStatement.setInt(2, l.getAutorId());
            if (l.getAnoPublicacion() == null) preparedStatement.setNull(3, Types.INTEGER); else preparedStatement.setInt(3, l.getAnoPublicacion());
            preparedStatement.setInt(4, l.getCantidadTotal());
            preparedStatement.setInt(5, l.getCantidadDisponible());
            preparedStatement.setString(6, l.getIsbn());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error actualizar libro: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(String isbn) {
        String sql = "DELETE FROM libros WHERE isbn = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, isbn);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminar libro: " + e.getMessage());
            return false;
        }
    }

    private Libro mapear(ResultSet ResultSet) throws SQLException {
        return new Libro(
                ResultSet.getString("isbn"),
                ResultSet.getString("titulo"),
                ResultSet.getObject("autor_id") != null ? ResultSet.getInt("autor_id") : null,
                ResultSet.getObject("ano_publicacion") != null ? ResultSet.getInt("ano_publicacion") : null,
                ResultSet.getInt("cantidad_total"),
                ResultSet.getInt("cantidad_disponible")
        );
    }

}