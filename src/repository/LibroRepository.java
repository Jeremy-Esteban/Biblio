package repository;

import db.Conexion;
import model.Libro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroRepository {

    public boolean agregarLibro(Libro libro) {
        String sql = "INSERT INTO libros VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setInt(3, libro.getAutorId());
            ps.setInt(4, libro.getAñoPublicacion());
            ps.setInt(5, libro.getCantidadTotal());
            ps.setInt(6, libro.getCantidadDisponible());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error agregando libro: " + e.getMessage());
            return false;
        }
    }

    public List<Libro> listarLibros() {
        List<Libro> lista = new ArrayList<>();

        String sql = "SELECT * FROM libros";

        try (Connection conn = Conexion.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Libro(
                        rs.getString("isbn"),
                        rs.getString("titulo"),
                        rs.getInt("autor_id"),
                        rs.getInt("año_publicacion"),
                        rs.getInt("cantidad_total"),
                        rs.getInt("cantidad_disponible")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Error listando libros: " + e.getMessage());
        }

        return lista;
    }
}
