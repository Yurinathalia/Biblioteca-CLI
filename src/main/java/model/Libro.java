package model;

public class Libro {

    // isbn numero unico que identifica un libro
    // integer como int pero como objeto

    private String isbn;
    private String titulo;
    private Integer autorId;
    private Integer anoPublicacion;
    private Integer cantidadTotal;
    private Integer cantidadDisponible;

    public Libro (String isbn, String titulo, Integer autorId, Integer anoPublicacion, Integer cantidadTotal, Integer cantidadDisponible){
        this.isbn = isbn;
        this.titulo = titulo;
        this.autorId = autorId;
        this.anoPublicacion = anoPublicacion;
        this.cantidadTotal = cantidadTotal;
        this.cantidadDisponible = cantidadDisponible;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAutorId() {
        return autorId;
    }

    public void setAutorId(Integer autorId) {
        this.autorId = autorId;
    }

    public Integer getAnoPublicacion() {
        return anoPublicacion;
    }

    public void setAnoPublicacion(Integer anoPublicacion) {
        this.anoPublicacion = anoPublicacion;
    }

    public Integer getCantidadTotal() {
        return cantidadTotal;
    }

    public void setCantidadTtotal(Integer cantidadTotal) {
        this.cantidadTotal = cantidadTotal;
    }

    public Integer getCantidadDisponible() {
        return cantidadDisponible;
    }

    public void setCantidadDisponible(Integer cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    @Override
    public String toString(){
        return isbn + ", " + titulo + ", disponibles: " + cantidadDisponible + "," + cantidadTotal;
    }

}
