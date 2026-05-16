package dao;

import model.Alumno;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import db.DatabaseConnection;

public class AlumnoDAO {

    public boolean agregarAlumno(Alumno alumno) {
        String sql = "INSERT INTO alumnos (carnet, nombres, apellidos, seccion, nota) VALUES (?,?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, alumno.getCarnet());
            pstmt.setString(2, alumno.getNombres());
            pstmt.setString(3, alumno.getApellidos());
            pstmt.setString(4, alumno.getSeccion());
            pstmt.setObject(5, alumno.getNota(), Types.DOUBLE);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al agregar alumno: " + e.getMessage());
            return false;
        }
    }

    public boolean ingresarNota(String carnet, double nota) {
        String sql = "UPDATE alumnos SET nota = ? WHERE carnet = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, nota);
            pstmt.setString(2, carnet);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al ingresar nota: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminarAlumno(String carnet) {
        String sql = "DELETE FROM alumnos WHERE carnet = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, carnet);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }

    public boolean actualizarAlumno(Alumno alumno) {
        String sql = "UPDATE alumnos SET nombres=?, apellidos=?, seccion=?, nota=? WHERE carnet=?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, alumno.getNombres());
            pstmt.setString(2, alumno.getApellidos());
            pstmt.setString(3, alumno.getSeccion());
            pstmt.setObject(4, alumno.getNota(), Types.DOUBLE);
            pstmt.setString(5, alumno.getCarnet());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    public List<Alumno> buscarAlumnos(String criterio) {
        List<Alumno> lista = new ArrayList<>();
        String sql = "SELECT * FROM alumnos WHERE carnet LIKE ? OR nombres LIKE ? OR apellidos LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String param = "%" + criterio + "%";
            pstmt.setString(1, param);
            pstmt.setString(2, param);
            pstmt.setString(3, param);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(mapearAlumno(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error en búsqueda: " + e.getMessage());
        }
        return lista;
    }

    public double getPromedioPorSeccion(String seccion) {
        String sql = "SELECT AVG(nota) AS promedio FROM alumnos WHERE seccion = ? AND nota IS NOT NULL";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, seccion);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("promedio");
            }
        } catch (SQLException e) {
            System.out.println("Error al calcular promedio: " + e.getMessage());
        }
        return 0.0;
    }

    public List<Alumno> listarAlumnosPorSeccion(String seccion, String ordenPor) {
        List<Alumno> lista = new ArrayList<>();
        String columna;
        switch (ordenPor.toLowerCase()) {
            case "nombre":
                columna = "nombres";
                break;
            case "apellidos":
                columna = "apellidos";
                break;
            case "nota":
                columna = "nota";
                break;
            default:
                columna = "carnet";
        }
        String sql = "SELECT * FROM alumnos WHERE seccion = ? ORDER BY " + columna;
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, seccion);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(mapearAlumno(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        }
        return lista;
    }

    private Alumno mapearAlumno(ResultSet rs) throws SQLException {
        Alumno a = new Alumno();
        a.setId(rs.getInt("id"));
        a.setCarnet(rs.getString("carnet"));
        a.setNombres(rs.getString("nombres"));
        a.setApellidos(rs.getString("apellidos"));
        a.setSeccion(rs.getString("seccion"));
        double nota = rs.getDouble("nota");
        a.setNota(rs.wasNull() ? null : nota);
        return a;
    }
}