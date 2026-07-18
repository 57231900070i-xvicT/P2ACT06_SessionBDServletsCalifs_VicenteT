package control;

import doa.DAOAlumno;
import doa.DAOCalificacion;
import doa.DAOMateria;
import modelo.Alumno;
import modelo.Materia;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;


@WebServlet("/SCalifs")
public class Servlet_Calificaciones extends HttpServlet 
{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        DAOMateria daoMateria = new DAOMateria();
        DAOCalificacion daoCalif = new DAOCalificacion();

        Integer idMateria = parseIntOrNull(request.getParameter("tfMateria"));
        Integer parcial = parseIntOrNull(request.getParameter("tfParcial"));

        leerFlash(request);
        request.setAttribute("materias", daoMateria.listar());
        request.setAttribute("idMateriaSel", idMateria);
        request.setAttribute("parcialSel", parcial);

        if (idMateria != null) 
        {
            request.setAttribute("calificaciones", daoCalif.listarPorMateria(idMateria));
        }

        getServletContext().getRequestDispatcher("/calif.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        DAOAlumno daoAlumno = new DAOAlumno();
        DAOCalificacion daoCalif = new DAOCalificacion();
        HttpSession session = request.getSession();

        String accion = request.getParameter("accion");
        Integer idMateria = parseIntOrNull(request.getParameter("tfMateria"));
        Integer parcial = parseIntOrNull(request.getParameter("tfParcial"));

        if ("Generar".equals(accion) && idMateria != null) 
        {
            ArrayList<Alumno> verificados = daoAlumno.listarVerificados();
            int agregados = daoCalif.generarOActualizarLista(idMateria, verificados);
            session.setAttribute("flashMensaje", "Lista generada. Alumnos agregados: " + agregados + ".");

        } else if ("Actualizar".equals(accion) && idMateria != null) 
        {
            ArrayList<Alumno> verificados = daoAlumno.listarVerificados();
            int agregados = daoCalif.generarOActualizarLista(idMateria, verificados);
            session.setAttribute("flashMensaje", (agregados > 0)
                    ? "Se agregaron " + agregados + " alumno(s) nuevo(s) verificado(s)."
                    : "No hay alumnos nuevos verificados para agregar.");

        } else if ("Guardar".equals(accion) && idMateria != null && parcial != null) 
        {
            String nlsParam = request.getParameter("tfNLs");
            if (nlsParam != null && !nlsParam.isBlank()) {
                for (String nlStr : nlsParam.split(",")) {
                    int nl = Integer.parseInt(nlStr.trim());
                    String valorStr = request.getParameter("cal_" + nl);
                    Double valor = (valorStr == null || valorStr.isBlank()) ? null : Double.parseDouble(valorStr);
                    daoCalif.guardarParcial(nl, idMateria, parcial, valor);
                }
            }
            session.setAttribute("flashMensaje", "Calificaciones guardadas.");
        }

        StringBuilder destino = new StringBuilder(request.getContextPath()).append("/SCalifs");
        if (idMateria != null) 
        {
            destino.append("?tfMateria=").append(idMateria);
            if (parcial != null) 
            {
                destino.append("&tfParcial=").append(parcial);
            }
        }
        response.sendRedirect(destino.toString());
    }

    private Integer parseIntOrNull(String s) 
    {
        if (s == null || s.isBlank()) 
        {
            return null;
        }
        try 
        {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private void leerFlash(HttpServletRequest request) 
    {
        HttpSession session = request.getSession(false);
        if (session == null) 
        {
            return;
        }
        Object mensaje = session.getAttribute("flashMensaje");
        if (mensaje != null) 
        {
            request.setAttribute("mensaje", mensaje);
            session.removeAttribute("flashMensaje");
        }
    }
}
