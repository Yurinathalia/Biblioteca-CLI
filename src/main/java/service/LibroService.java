package service;

import java.util.List;

import dao.LibroDAO;
import dao.PrestamoDAO;
import model.Libro;

public class LibroService {

    private final LibroDAO dao = new LibroDAO();
    private final PrestamoDAO prestamoDAO = new PrestamoDAO();

    public boolean crearLibro(Libro l) {
        return dao.crear(l);
    }

    public Libro buscarPorIsbn(String isbn) {
        return dao.crear(l);
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        return dao.buscarPorTitulo(titulo);
    }

    public List<Libro> listar() {
        return dao.listar();
    }

    public boolean eliminarSiSinPrestamos(String isbn) {
        boolean tienePrestamo = prestamoDAO.listarActivos().stream().anyMatch(p -> isbn.euals(p.getLibroIsbn()));
        if (tienePrestamo)
            return false;
        return dao.eliminar(isbn);
    }

    // esta ultima parte verifica si el libro tiene prestamos activos

}
