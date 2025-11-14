package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IncidenciaDAO {
    private Connection conn;

    public IncidenciaDAO() {
        // Establecer conexión con la base de datos MySQL
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost/bd_incidencias", "usuario", "contraseña");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean registrarIncidencia(Incidencia incidencia) {
        try {
            String sql = "INSERT INTO incidencia(tipo, aula, fecha, estado, descripcion) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, incidencia.getTipo());
            stmt.setString(2, incidencia.getAula());
            stmt.setDate(3, new java.sql.Date(incidencia.getFecha().getTime()));
            stmt.setString(4, incidencia.getEstado());
            stmt.setString(5, incidencia.getDescripcion());
            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean modificarIncidencia(Incidencia incidencia) {
        try {
            String sql = "UPDATE incidencia SET tipo = ?, aula = ?, fecha = ?, estado = ?, descripcion = ? WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, incidencia.getTipo());
            stmt.setString(2, incidencia.getAula());
            stmt.setDate(3, new java.sql.Date(incidencia.getFecha().getTime()));
            stmt.setString(4, incidencia.getEstado());
            stmt.setString(5, incidencia.getDescripcion());
            stmt.setInt(6, incidencia.getId());
            int rowsUpdated = stmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminarIncidencia(int id) {
        try {
            String sql = "DELETE FROM incidencia WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            int rowsDeleted = stmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Incidencia> obtenerIncidencias() {
        List<Incidencia> incidencias = new ArrayList<>();
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM incidencia");
            while (rs.next()) {
                Incidencia incidencia = new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getDate("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                );
                incidencias.add(incidencia);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return incidencias;
    }
    public List<Incidencia> buscarIncidencias(String criterio) {
        List<Incidencia> incidencias = new ArrayList<>();
        try {
            String sql = "SELECT * FROM incidencia WHERE tipo LIKE ? OR aula LIKE ? OR estado LIKE ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            String busqueda = "%" + criterio + "%";  // Usar el criterio de búsqueda con comodín
            stmt.setString(1, busqueda);
            stmt.setString(2, busqueda);
            stmt.setString(3, busqueda);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Incidencia incidencia = new Incidencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("aula"),
                        rs.getDate("fecha"),
                        rs.getString("estado"),
                        rs.getString("descripcion")
                );
                incidencias.add(incidencia);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return incidencias;
    }
}

