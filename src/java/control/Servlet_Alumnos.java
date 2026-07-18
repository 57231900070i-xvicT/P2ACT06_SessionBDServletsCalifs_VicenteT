package control;

import doa.DAOAlumno;
import modelo.Alumno;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;


@WebServlet("/SAlumnos")
public class Servlet_Alumnos extends HttpServlet
{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        DAOAlumno dao = new DAOAlumno();
        Alumno edit = null;

        if ("Editar".equals(request.getParameter("accion"))) 
        {
            edit = dao.buscarPorNL(Integer.parseInt(request.getParameter("tfNL")));
        }

        leerFlash(request);
        request.setAttribute("edit", edit);
        request.setAttribute("todos", dao.listar());
        getServletContext().getRequestDispatcher("/alumno.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        DAOAlumno dao = new DAOAlumno();
        String accion = request.getParameter("accion");
        HttpSession session = request.getSession();

        if ("Agregar".equals(accion)) {
            String correo = request.getParameter("tfCorreo");

            if (dao.correoExiste(correo)) {
                request.setAttribute("error", "Ya existe un alumno registrado con ese correo.");
                request.setAttribute("todos", dao.listar());
                getServletContext().getRequestDispatcher("/alumno.jsp").forward(request, response);
                return;
            }

            Alumno a = new Alumno();
            a.setNombres(request.getParameter("tfNombres"));
            a.setApellidoP(request.getParameter("tfApellidoP"));
            a.setApellidoM(request.getParameter("tfApellidoM"));
            a.setCorreo(correo);
            dao.agregar(a);
            session.setAttribute("flashMensaje", "Alumno dado de alta correctamente.");

        } else if ("Modificar".equals(accion)) {
            Alumno a = new Alumno();
            a.setNL(Integer.parseInt(request.getParameter("tfNL")));
            a.setNombres(request.getParameter("tfNombres"));
            a.setApellidoP(request.getParameter("tfApellidoP"));
            a.setApellidoM(request.getParameter("tfApellidoM"));
            a.setCorreo(request.getParameter("tfCorreo"));
            dao.editar(a);
            session.setAttribute("flashMensaje", "Alumno actualizado correctamente.");

        } else if ("Eliminar".equals(accion)) {
            dao.eliminar(Integer.parseInt(request.getParameter("tfNL")));
            session.setAttribute("flashMensaje", "Alumno eliminado.");
        }

        response.sendRedirect(request.getContextPath() + "/SAlumnos");
    }

    private void leerFlash(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return;
        }
        Object mensaje = session.getAttribute("flashMensaje");
        if (mensaje != null) {
            request.setAttribute("mensaje", mensaje);
            session.removeAttribute("flashMensaje");
        }
    }
}
