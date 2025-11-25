package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;  
import java.util.ArrayList;
import java.util.List;

import bd.Conexion;
import model.Autor;

public class AutorDAO {

    public Autor crear(Autor autor) {
        String sql = "INSERT INTO autores (nombre, nacionalidad) VALUES (?, ?)";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, autor.getNombre());
            preparedStatement.setString(2, autor.getNacionalidad());
            preparedStatement.executeUpdate();

            try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    autor.setId(resultSet.getInt(1));
                }
                return autor;
            } catch (SQLException e) {
                System.out.println("Error obteniendo claves generadas: " + e.getMessage());
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Error creando autor: " + e.getMessage());
            return null;
        }
    }

    public Autor buscaPorId(int id) {
        String sql = "SELECT * FROM autores WHERE id = ?";
        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);  // Corregido: índice 1, valor id

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return new Autor(resultSet.getInt("id"), resultSet.getString("nombre"), resultSet.getString("nacionalidad"));  // Sintaxis corregida
                }
            }
        } catch (SQLException e) {
            System.out.println("Se encontró un error buscando el autor: " + e.getMessage());
        }
        return null;
    }

    public List<Autor> listar() {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Autor(rs.getInt("id"), rs.getString("nombre"), rs.getString("nacionalidad")));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar autores: " + e.getMessage());
        }
        return lista;
    }
}
//DAO es data accets object guarda esto en la base de datos