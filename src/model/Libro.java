package model;

public class Libro {

    private String isbn;
    private String titulo;
    private int autorId;
    private int añoPublicacion;
    private int cantidadTotal;
    private int cantidadDisponible;

    public Libro() {}

    public Libro(String isbn, String titulo, int autorId, int añoPublicacion,
                 int cantidadTotal, int cantidadDisponible) {

        this.isbn = isbn;
        this.titulo = titulo;
        this.autorId = autorId;
        this.añoPublicacion = añoPublicacion;
        this.cantidadTotal = cantidadTotal;
        this.cantidadDisponible = cantidadDisponible;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public int getAutorId() { return autorId; }
    public int getAñoPublicacion() { return añoPublicacion; }
    public int getCantidadTotal() { return cantidadTotal; }
    public int getCantidadDisponible() { return cantidadDisponible; }

    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutorId(int autorId) { this.autorId = autorId; }
    public void setAñoPublicacion(int añoPublicacion) { this.añoPublicacion = añoPublicacion; }
    public void setCantidadTotal(int cantidadTotal) { this.cantidadTotal = cantidadTotal; }
    public void setCantidadDisponible(int cantidadDisponible) { this.cantidadDisponible = cantidadDisponible; }

    @Override
    public String toString() {
        return "Libro{isbn='" + isbn + "', titulo='" + titulo + "', autorId=" + autorId +
                ", año=" + añoPublicacion + ", total=" + cantidadTotal +
                ", disponible=" + cantidadDisponible + "}";
    }
}
