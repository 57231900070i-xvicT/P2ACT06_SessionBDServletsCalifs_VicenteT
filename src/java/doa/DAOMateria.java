package doa;

import modelo.Materia;
import conexion.ConexionMySQL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DAOMateria
{

    public ArrayList<Materia> listar() 
    {
        ArrayList<Materia> lista = new ArrayList<>();
        String sql = "SELECT * FROM materias ORDER BY nombre_materia";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery())
        {
            while (rs.next()) 
            {
                lista.add(new Materia(rs.getInt("id"), rs.getString("nombre_materia")));
            }
        } catch (SQLException e)
        {
            e.printStackTrace();
        }
        return lista;
    }

    public Materia buscarPorId(int id) {
        String sql = "SELECT * FROM materias WHERE id = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) 
            {
                if (rs.next()) 
                {
                    return new Materia(rs.getInt("id"), rs.getString("nombre_materia"));
                }
            }
        } catch (SQLException e) 
        {
            e.printStackTrace();
        }
        return null;
    }

    public boolean agregar(Materia m) 
    {
        String sql = "INSERT INTO materias (nombre_materia) VALUES (?)";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombreMateria());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    public boolean editar(Materia m) 
    {
        String sql = "UPDATE materias SET nombre_materia = ? WHERE id = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombreMateria());
            ps.setInt(2, m.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) 
    {
        String sql = "DELETE FROM materias WHERE id = ?";
        try (Connection con = ConexionMySQL.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) 
        {
            e.printStackTrace();
            return false;
        }
    }
}
