package model;


// Clase que representa a un autor dentro del sistema
public class Autor {
    private int id;
    private String nombre;
    private String nacionalidad;

    public Autor() {}

    public Autor(int id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }
// Constructor sin id (útil cuando el id lo genera la base de datos automáticamente)
    public Autor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }
    
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getNacionalidad() { return nacionalidad; }

    public void setId(int id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

// Representación en texto del objeto (útil para debug y logs
    @Override
    public String toString() {
        return "Autor{id=" + id + ", nombre='" + nombre + "', nacionalidad='" + nacionalidad + "'}";
    }
}
