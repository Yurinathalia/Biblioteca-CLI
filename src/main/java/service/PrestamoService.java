package service;

import java.time.LocalDate;
import java.util.List;

import dao.LibroDAO;
import dao.PrestamoDAO;
import model.Libro;
import model.Prestamo;

public class PrestamoService {

    private final PrestamoDAO dao = new PrestamoDAO();
    private final LibroDAO libroDAO = new LibroDAO();

    public boolean realizaPrestamo(String isbn, int socioId, LocalDate fechaPrestamo,
            LocalDate fechaDevolucionPrevista) {
        Libro libro = libroDAO.buscarPorIsbn(isbn);
        if (libro == null) {
            System.out.println("Libro no existente:");
            return false;
        }
        if (libro.getCantidadDisponible() <= 0) {
            System.out.println("No hay ejemplares disponibles");
            return false;
        }

//el  -1 sirve para restar una unidad porque un libro fue prestado

        libro.setCantidadDisponible(libro.getCantidadDisponible() - 1);
        if (!libroDAO.actualizar(libro)) {
            System.out.println("Hay un error al actualizar la disponibilicad del libro");
            return false;
        }

// esta parte crea un nuevo préstamo, le asigna todos los datos necesarios y lo guarda en la base de datos

        Prestamo prestamo = new Prestamo();
        prestamo.setLibroIsbn(isbn);
        prestamo.setSocioId(socioId);
        prestamo.setFechaPrestamo(fechaPrestamo);
        prestamo.setFechaDevolucionPrevista(fechaDevolucionPrevista);
        prestamo.setEstado("PRESTADO");
        return dao.crear(prestamo);

    }

    public boolean devolverPrestamo(int prestamoId, LocalDate fechaDevolucion) {
        Prestamo prestamo = dao.buscarPorId(prestamoId);
        if (prestamo == null) {
            System.out.println("El préstamo no fue encontrado.");
            return false;
        }
        if (!"Prestado".equals(prestamo.getEstado())) {
            System.out.println("El préstamo ya fue devuelto.");
            return false;
        }

        boolean ok = dao.devolver(prestamoId, fechaDevolucion);
        if (!ok)
            return false;

        // si no salio bien, devuelve false automaticamente

        Libro libro = libroDAO.buscarPorIsbn(prestamo.getLibroIsbn());
        if (libro != null) {
            libro.setCantidadDisponible(libro.getCantidadDisponible() + 1);
            libroDAO.actualizar(libro);
        }
        return true;
    }

    // devuelve una lista de los prestamos que estan activos

    public List<Prestamo> listarActivos() {
        return dao.listarActivos();
    }

    public List<Prestamo> listarPorSocio(int socioId) {
        return dao.listarPorSocio(socioId);
    }

}
