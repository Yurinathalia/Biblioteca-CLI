package service;

import java.util.List;

import dao.PrestamoDAO;
import dao.SocioDAO;
import model.Socio;

public class SocioService {

    private final SocioDAO dao = new SocioDAO();
    private final PrestamoDAO prestamoDAO = new PrestamoDAO();

    public boolean crearSocio(Socio socio) {
        return dao.crear(socio);
    }

    public Socio buscarPorDni(String dni) {
        return dao.buscarPorDni(dni);
    }

    public List<Socio> listar() {
        return dao.listar();
    }

    public boolean actualizar(Socio socio){
        return dao.actualizar(socio);
    }
    public boolean eliminarSinPrestamos(int id){
        boolean tienePrestamos = prestamoDAO.listarPorSocio(id).stream().anyMatch(prestamo -> "Prestado".equals(prestamo.getEstado()));
        if (tienePrestamos) {
            return false;
            return dao.eliminar(id);
        }
            
    }

}
