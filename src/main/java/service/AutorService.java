package service;

import java.util.List;

import model.Autor;

import dao.AutorDAO;

public class AutorService {
    private final AutorDAO dao = new AutorDAO();

    public Autor crearAutor(String nombre, String nacionalidad) {
        Autor autor = new Autor(nombre, nacionalidad);
        return dao.crear(autor);
    }

    public Autor buscarPorId(int id) {
        return dao.buscarPorId(id);
    }

    public List<Autor> listar() {
        return dao.listar();
    }
}