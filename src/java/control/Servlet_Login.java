package control;

import doa.DAOAlumno;
import doa.DAOUsuario;
import modelo.Alumno;
import modelo.Usuario;
import util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;


@WebServlet("/SLogin")
public class Servlet_Login extends HttpServlet 
{

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);
        if (session != null) 
        {
            Object mensaje = session.getAttribute("flashMensaje");
            if (mensaje != null) 
            {
                request.setAttribute("mensaje", mensaje);
                session.removeAttribute("flashMensaje");
            }
        }
        getServletContext().getRequestDispatcher("/login_usuario.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException 
    {
        response.setContentType("text/html;charset=UTF-8");

        String correo = request.getParameter("tfCorreo");
        String password = request.getParameter("tfPassword");

        DAOUsuario daoUsuario = new DAOUsuario();
        Usuario u = (correo != null && password != null) ? daoUsuario.buscarPorCorreo(correo) : null;

        String error = null;
        if (u == null || !PasswordUtil.verificar(password, u.getContrasena())) 
        {
            error = "Correo o contraseña incorrectos.";
        } else if (!u.isCorreoVerificado()) 
        {
            error = "Debes verificar tu correo antes de iniciar sesión.";
        }

        if (error != null) 
        {
            request.setAttribute("error", error);
            getServletContext().getRequestDispatcher("/login_usuario.jsp").forward(request, response);
            return;
        }

        HttpSession session = request.getSession();

        if (u.esDocente()) 
        {
            session.setAttribute("docente", u);
            session.setAttribute("rol", "docente");
            response.sendRedirect(request.getContextPath() + "/SMaterias");
            return;
        }

        // Rol alumno: se recupera su registro académico (nombre, correo) por NL enlazado.
        DAOAlumno daoAlumno = new DAOAlumno();
        Alumno a = (u.getNlAlumno() != null) ? daoAlumno.buscarPorNL(u.getNlAlumno()) : null;

        if (a == null) 
        {
            request.setAttribute("error", "No se encontró tu información académica. Contacta a tu docente.");
            getServletContext().getRequestDispatcher("/login_usuario.jsp").forward(request, response);
            return;
        }

        session.setAttribute("alumno", a);
        session.setAttribute("rol", "alumno");
        response.sendRedirect(request.getContextPath() + "/SMisCalificaciones");
    }
}
