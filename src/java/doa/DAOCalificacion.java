package doa;

import modelo.Calificacion;
import modelo.Alumno;
import conexion.ConexionMySQL;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOCalificacion 
{

    private static Double getDoubleOrNull(ResultSet rs, String columna) throws SQLException {
        Object valor = rs.getObject(columna);
        if (valor == null) 
        {
            return null;
        }
        if (valor instanceof BigDecimal) {
            return ((BigDecimal) valor).doubleValue();
        }
        if (valor instanceof Number) 
        {
            return ((Number) valor).doubleValue();
        }
        return Double.valueOf(valor.toString());
    }

    
    public ArrayList<Calificacion> listarPorMateria(int idMateria) 
    {
        ArrayList<Calificacion> lista = new ArrayList<>();
        String sql = "SELECT c.*, a.nombres, a.apellidoP, a.apellidoM "
                + "FROM calificaciones c JOIN alumnos a ON c.NL_alumno = a.NL "
                + "WHERE c.id_materia = ? ORDER BY a.NL";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setInt(1, idMateria);
            try (ResultSet rs = ps.executeQuery()) 
            {
                while (rs.next()) {
                    Calificacion c = new Calificacion();
                    c.setNLAlumno(rs.getInt("NL_alumno"));
                    c.setIdMateria(rs.getInt("id_materia"));
                    c.setP1(getDoubleOrNull(rs, "p1"));
                    c.setP2(getDoubleOrNull(rs, "p2"));
                    c.setP3(getDoubleOrNull(rs, "p3"));
                    c.setPromedioFinal(getDoubleOrNull(rs, "promedio_final"));
                    c.setNombreAlumno(rs.getString("nombres") + " " + rs.getString("apellidoP") + " " + rs.getString("apellidoM"));
                    lista.add(c);
                }
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean existeRegistro(int NLAlumno, int idMateria) {
        String sql = "SELECT NL_alumno FROM calificaciones WHERE NL_alumno = ? AND id_materia = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, NLAlumno);
            ps.setInt(2, idMateria);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean insertarVacio(int NLAlumno, int idMateria) {
        String sql = "INSERT INTO calificaciones (NL_alumno, id_materia) VALUES (?, ?)";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, NLAlumno);
            ps.setInt(2, idMateria);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Genera o actualiza la lista de calificaciones de una materia: agrega
     * únicamente los alumnos verificados que todavía no tengan fila para esa
     * materia. No modifica ni borra calificaciones ya capturadas.
     * Sirve tanto para "Generar lista" (primera vez) como para "Actualizar lista".
     */
    public int generarOActualizarLista(int idMateria, ArrayList<Alumno> alumnosVerificados) {
        int agregados = 0;
        for (Alumno a : alumnosVerificados) {
            if (!existeRegistro(a.getNL(), idMateria)) {
                if (insertarVacio(a.getNL(), idMateria)) {
                    agregados++;
                }
            }
        }
        return agregados;
    }

    /** Guarda la calificación de un parcial (1, 2 o 3) y recalcula el promedio final. */
    public boolean guardarParcial(int NLAlumno, int idMateria, int parcial, Double valor) {
        String columna = switch (parcial) {
            case 1 -> "p1";
            case 2 -> "p2";
            case 3 -> "p3";
            default -> throw new IllegalArgumentException("Parcial inválido: " + parcial);
        };

        String sqlUpdate = "UPDATE calificaciones SET " + columna + " = ? WHERE NL_alumno = ? AND id_materia = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
            if (valor == null) {
                ps.setNull(1, java.sql.Types.DECIMAL);
            } else {
                ps.setDouble(1, valor);
            }
            ps.setInt(2, NLAlumno);
            ps.setInt(3, idMateria);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        return recalcularPromedio(NLAlumno, idMateria);
    }

    /** Promedio final = promedio de los parciales que ya se hayan capturado (ignora los NULL). */
    private boolean recalcularPromedio(int NLAlumno, int idMateria) {
        String sqlSelect = "SELECT p1, p2, p3 FROM calificaciones WHERE NL_alumno = ? AND id_materia = ?";
        Double p1 = null, p2 = null, p3 = null;

        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlSelect)) {
            ps.setInt(1, NLAlumno);
            ps.setInt(2, idMateria);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p1 = getDoubleOrNull(rs, "p1");
                    p2 = getDoubleOrNull(rs, "p2");
                    p3 = getDoubleOrNull(rs, "p3");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

        double suma = 0;
        int contador = 0;
        if (p1 != null) { suma += p1; contador++; }
        if (p2 != null) { suma += p2; contador++; }
        if (p3 != null) { suma += p3; contador++; }

        Double promedio = (contador > 0) ? (suma / contador) : null;

        String sqlUpdate = "UPDATE calificaciones SET promedio_final = ? WHERE NL_alumno = ? AND id_materia = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
            if (promedio == null) {
                ps.setNull(1, java.sql.Types.DECIMAL);
            } else {
                ps.setDouble(1, Math.round(promedio * 10.0) / 10.0);
            }
            ps.setInt(2, NLAlumno);
            ps.setInt(3, idMateria);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Todas las calificaciones de todas las materias, agrupables por alumno para la vista de consulta general del docente. */
    public ArrayList<Calificacion> listarTodas(Integer idMateriaFiltro) {
        ArrayList<Calificacion> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT c.*, a.nombres, a.apellidoP, a.apellidoM, m.nombre_materia "
                + "FROM calificaciones c "
                + "JOIN alumnos a ON c.NL_alumno = a.NL "
                + "JOIN materias m ON c.id_materia = m.id ");
        if (idMateriaFiltro != null) {
            sql.append("WHERE c.id_materia = ? ");
        }
        sql.append("ORDER BY a.NL, m.nombre_materia");

        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            if (idMateriaFiltro != null) {
                ps.setInt(1, idMateriaFiltro);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Calificacion c = new Calificacion();
                    c.setNLAlumno(rs.getInt("NL_alumno"));
                    c.setIdMateria(rs.getInt("id_materia"));
                    c.setP1(getDoubleOrNull(rs, "p1"));
                    c.setP2(getDoubleOrNull(rs, "p2"));
                    c.setP3(getDoubleOrNull(rs, "p3"));
                    c.setPromedioFinal(getDoubleOrNull(rs, "promedio_final"));
                    c.setNombreAlumno(rs.getString("nombres") + " " + rs.getString("apellidoP") + " " + rs.getString("apellidoM"));
                    c.setNombreMateria(rs.getString("nombre_materia"));
                    lista.add(c);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /** Todas las calificaciones de un alumno en todas las materias (para su vista de consulta). */
    public ArrayList<Calificacion> listarPorAlumno(int NLAlumno) {
        ArrayList<Calificacion> lista = new ArrayList<>();
        String sql = "SELECT c.*, m.nombre_materia FROM calificaciones c "
                + "JOIN materias m ON c.id_materia = m.id WHERE c.NL_alumno = ? ORDER BY m.nombre_materia";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, NLAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Calificacion c = new Calificacion();
                    c.setNLAlumno(rs.getInt("NL_alumno"));
                    c.setIdMateria(rs.getInt("id_materia"));
                    c.setP1(getDoubleOrNull(rs, "p1"));
                    c.setP2(getDoubleOrNull(rs, "p2"));
                    c.setP3(getDoubleOrNull(rs, "p3"));
                    c.setPromedioFinal(getDoubleOrNull(rs, "promedio_final"));
                    c.setNombreMateria(rs.getString("nombre_materia"));
                    lista.add(c);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
