package repository;

import db.Conexion;
import model.Autor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorRepository {
 // Método para crear un nuevo autor en la base de datos
    public boolean crearAutor(Autor autor) {
        String sql = "INSERT INTO autores (nombre, nacionalidad) VALUES (?, ?)";
        
        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getNacionalidad());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error guardando autor: " + e.getMessage());
            return false;
        }
    }

    public List<Autor> listarAutores() {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";
// try-with-resources: conexión, statement y resultset se cierran solos
        try (Connection conn = Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Autor(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("nacionalidad")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error listando autores: " + e.getMessage());
        }
 // Se retorna la lista (puede venir vacía si hay error o no hay registros)
        return lista;
    }
}
