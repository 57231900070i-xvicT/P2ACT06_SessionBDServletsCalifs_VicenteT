package doa;

import modelo.Alumno;
import conexion.ConexionMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class DAOAlumno {

    public ArrayList<Alumno> listar() {
        ArrayList<Alumno> lista = new ArrayList<>();
        String sql = "SELECT * FROM alumnos ORDER BY NL";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    /**
     * Solo los alumnos cuya cuenta (en la tabla usuarios) ya tiene el correo
     * verificado (para generar la lista de calificaciones).
     */
    public ArrayList<Alumno> listarVerificados() {
        ArrayList<Alumno> lista = new ArrayList<>();
        String sql = "SELECT a.* FROM alumnos a "
                + "JOIN usuarios u ON u.correo = a.correo "
                + "WHERE u.rol = 'Alumno' AND u.correo_verificado = true ORDER BY a.NL";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapear(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean correoExiste(String correo) {
        String sql = "SELECT NL FROM alumnos WHERE correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Alumno buscarPorNL(int NL) {
        String sql = "SELECT * FROM alumnos WHERE NL = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, NL);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Alumno buscarPorCorreo(String correo) {
        String sql = "SELECT * FROM alumnos WHERE correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /** Alta académica hecha por el docente: solo nombre y correo, sin credenciales. */
    public boolean agregar(Alumno a) {
        String sql = "INSERT INTO alumnos (nombres, apellidoP, apellidoM, correo) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombres());
            ps.setString(2, a.getApellidoP());
            ps.setString(3, a.getApellidoM());
            ps.setString(4, a.getCorreo());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editar(Alumno a) {
        String sql = "UPDATE alumnos SET nombres = ?, apellidoP = ?, apellidoM = ?, correo = ? WHERE NL = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombres());
            ps.setString(2, a.getApellidoP());
            ps.setString(3, a.getApellidoM());
            ps.setString(4, a.getCorreo());
            ps.setInt(5, a.getNL());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int NL) {
        String sql = "DELETE FROM alumnos WHERE NL = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, NL);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Alumno mapear(ResultSet rs) throws SQLException {
        Alumno a = new Alumno();
        a.setNL(rs.getInt("NL"));
        a.setNombres(rs.getString("nombres"));
        a.setApellidoP(rs.getString("apellidoP"));
        a.setApellidoM(rs.getString("apellidoM"));
        a.setCorreo(rs.getString("correo"));
        return a;
    }
}
