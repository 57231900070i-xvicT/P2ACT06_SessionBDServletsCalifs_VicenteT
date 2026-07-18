package control;

import doa.DAOCalificacion;
import doa.DAOMateria;
import modelo.Calificacion;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;


@WebServlet("/SConsultaCalifs")
public class Servlet_ConsultaCalificaciones extends HttpServlet 
{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        response.setContentType("text/html;charset=UTF-8");

        DAOMateria daoMateria = new DAOMateria();
        DAOCalificacion daoCalif = new DAOCalificacion();

        Integer idMateria = parseIntOrNull(request.getParameter("tfMateria"));
        String vista = request.getParameter("tfVista");
        if (vista == null || vista.isBlank())
        {
            vista = "todos";
        }

        ArrayList<Calificacion> todas = daoCalif.listarTodas(idMateria);

        // Agrupa por alumno preservando el orden (NL), así cada alumno se
        // muestra una sola vez con la lista de sus materias debajo.
        LinkedHashMap<Integer, ArrayList<Calificacion>> porAlumno = new LinkedHashMap<>();
        for (Calificacion c : todas) 
        {
            porAlumno.computeIfAbsent(c.getNLAlumno(), k -> new ArrayList<>()).add(c);
        }

        request.setAttribute("porAlumno", porAlumno);
        request.setAttribute("materias", daoMateria.listar());
        request.setAttribute("idMateriaSel", idMateria);
        request.setAttribute("vistaSel", vista);
        request.setAttribute("totalAlumnos", porAlumno.size());

        getServletContext().getRequestDispatcher("/consulta_calificaciones.jsp").forward(request, response);
    }

    private Integer parseIntOrNull(String s) 
    {
        if (s == null || s.isBlank()) {
            return null;
        }
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
