package control;

import doa.DAOMateria;
import modelo.Materia;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/SMaterias")
public class Servlet_Materias extends HttpServlet 
{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        response.setContentType("text/html;charset=UTF-8");

        DAOMateria dao = new DAOMateria();
        Materia edit = null;

        if ("Editar".equals(request.getParameter("accion"))) 
        {
            edit = dao.buscarPorId(Integer.parseInt(request.getParameter("tfId")));
        }

        leerFlash(request);
        request.setAttribute("edit", edit);
        request.setAttribute("todas", dao.listar());
        getServletContext().getRequestDispatcher("/materia.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        DAOMateria dao = new DAOMateria();
        String accion = request.getParameter("accion");
        HttpSession session = request.getSession();

        if ("Agregar".equals(accion)) 
        {
            Materia m = new Materia();
            m.setNombreMateria(request.getParameter("tfNombreMateria"));
            dao.agregar(m);
            session.setAttribute("flashMensaje", "Materia agregada correctamente.");

        } else if ("Modificar".equals(accion)) 
        {
            Materia m = new Materia();
            m.setId(Integer.parseInt(request.getParameter("tfId")));
            m.setNombreMateria(request.getParameter("tfNombreMateria"));
            dao.editar(m);
            session.setAttribute("flashMensaje", "Materia actualizada correctamente.");

        } else if ("Eliminar".equals(accion)) 
        {
            dao.eliminar(Integer.parseInt(request.getParameter("tfId")));
            session.setAttribute("flashMensaje", "Materia eliminada.");
        }

        response.sendRedirect(request.getContextPath() + "/SMaterias");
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
