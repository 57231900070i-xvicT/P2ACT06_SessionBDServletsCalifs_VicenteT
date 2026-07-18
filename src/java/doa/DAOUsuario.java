package doa;

import modelo.Usuario;
import conexion.ConexionMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

public class DAOUsuario 
{

    public boolean correoExiste(String correo) 
    {
        String sql = "SELECT id_usuario FROM usuarios WHERE correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) 
            {
                return rs.next();
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    /** Indica si ya existe un docente registrado en el sistema (solo se permite uno). */
    public boolean existeDocente() 
    {
        String sql = "SELECT COUNT(*) FROM usuarios WHERE rol = 'Docente'";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) 
        {
            if (rs.next()) 
            {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e)
        {
            e.printStackTrace();
        }
        return false;
    }

    /** Registra una cuenta de docente (captura nombre completo, correo y contraseña). */
    public boolean registrarDocente(Usuario u) 
    {
        String sql = "INSERT INTO usuarios (nombres, apellidoP, apellidoM, correo, contrasena, rol, "
                + "codigo_verificacion, expiracion_codigo, correo_verificado) "
                + "VALUES (?, ?, ?, ?, ?, 'Docente', ?, ?, false)";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getNombres());
            ps.setString(2, u.getApellidoP());
            ps.setString(3, u.getApellidoM());
            ps.setString(4, u.getCorreo());
            ps.setString(5, u.getContrasena());
            ps.setString(6, u.getCodigoVerificacion());
            ps.setTimestamp(7, u.getExpiracionCodigo());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    /** Registra una cuenta de alumno (solo correo y contraseña), enlazada a su registro académico por NL. */
    public boolean registrarAlumno(Usuario u) 
    {
        String sql = "INSERT INTO usuarios (correo, contrasena, rol, nl_alumno, "
                + "codigo_verificacion, expiracion_codigo, correo_verificado) "
                + "VALUES (?, ?, 'Alumno', ?, ?, ?, false)";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getCorreo());
            ps.setString(2, u.getContrasena());
            ps.setInt(3, u.getNlAlumno());
            ps.setString(4, u.getCodigoVerificacion());
            ps.setTimestamp(5, u.getExpiracionCodigo());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    public Usuario buscarPorCorreo(String correo) 
    {
        String sql = "SELECT * FROM usuarios WHERE correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) 
            {
                if (rs.next()) 
                {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
        return null;
    }

    public boolean actualizarCodigo(String correo, String codigo, Timestamp expiracion) 
    {
        String sql = "UPDATE usuarios SET codigo_verificacion = ?, expiracion_codigo = ? WHERE correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.setTimestamp(2, expiracion);
            ps.setString(3, correo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    public boolean verificarCorreo(String correo) 
    {
        String sql = "UPDATE usuarios SET correo_verificado = true, codigo_verificacion = NULL WHERE correo = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, correo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    private Usuario mapear(ResultSet rs) throws SQLException 
    {
        Usuario u = new Usuario();
        u.setIdUsuario(rs.getInt("id_usuario"));
        u.setNombres(rs.getString("nombres"));
        u.setApellidoP(rs.getString("apellidoP"));
        u.setApellidoM(rs.getString("apellidoM"));
        u.setCorreo(rs.getString("correo"));
        u.setContrasena(rs.getString("contrasena"));
        u.setRol(rs.getString("rol"));
        u.setCodigoVerificacion(rs.getString("codigo_verificacion"));
        u.setExpiracionCodigo(rs.getTimestamp("expiracion_codigo"));
        u.setCorreoVerificado(rs.getBoolean("correo_verificado"));
        u.setFechaCreacion(rs.getTimestamp("fecha_creacion"));

        int nl = rs.getInt("nl_alumno");
        u.setNlAlumno(rs.wasNull() ? null : nl);

        return u;
    }
}
