package control;

import doa.DAOAlumno;
import doa.DAOUsuario;
import modelo.Alumno;
import modelo.Usuario;
import util.CodigoUtil;
import util.EmailUtil;
import util.PasswordUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/SRegistroAlumno")
public class Servlet_RegistroAlumno extends HttpServlet 
{

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        if (!"POST".equalsIgnoreCase(request.getMethod())) 
        {
            getServletContext().getRequestDispatcher("/reg_alumno.jsp").forward(request, response);
            return;
        }

        String correo = request.getParameter("tfCorreo");
        String password = request.getParameter("tfPassword");

        if (correo == null || correo.isBlank() || password == null || password.isBlank()) 
        {
            request.setAttribute("error", "Completa todos los campos.");
            getServletContext().getRequestDispatcher("/reg_alumno.jsp").forward(request, response);
            return;
        }

        DAOAlumno daoAlumno = new DAOAlumno();
        Alumno alumnoAcademico = daoAlumno.buscarPorCorreo(correo);

        if (alumnoAcademico == null) 
        {
            request.setAttribute("error",
                    "Ese correo no ha sido registrado previamente por un docente. "
                    + "Pide a tu docente que te dé de alta antes de registrarte.");
            request.setAttribute("correo", correo);
            getServletContext().getRequestDispatcher("/reg_alumno.jsp").forward(request, response);
            return;
        }

        DAOUsuario daoUsuario = new DAOUsuario();
        Usuario existente = daoUsuario.buscarPorCorreo(correo);

        if (existente != null) 
        {
            if (existente.isCorreoVerificado()) 
            {
                request.setAttribute("error", "Ya existe una cuenta con ese correo. Inicia sesión.");
                request.setAttribute("correo", correo);
                getServletContext().getRequestDispatcher("/reg_alumno.jsp").forward(request, response);
                return;
            }

            // Se registró antes pero nunca verificó su correo: se le reenvía un
            // código nuevo y se le manda directo a la verificación, en vez de
            // dejarlo atorado sin poder ni registrarse ni iniciar sesión.
            String codigoReenvio = CodigoUtil.generarCodigo();
            daoUsuario.actualizarCodigo(correo, codigoReenvio, CodigoUtil.calcularExpiracion());
            EmailUtil.enviarCorreoVerificacion(correo, codigoReenvio);
            HttpSession session = request.getSession();
            session.setAttribute("correoPendiente", correo);
            response.sendRedirect(request.getContextPath() + "/verificar_alumno.jsp");
            return;
        }

        Usuario u = new Usuario();
        u.setCorreo(correo);
        u.setContrasena(PasswordUtil.encriptar(password));
        u.setNlAlumno(alumnoAcademico.getNL());

        String codigo = CodigoUtil.generarCodigo();
        u.setCodigoVerificacion(codigo);
        u.setExpiracionCodigo(CodigoUtil.calcularExpiracion());

        boolean ok = daoUsuario.registrarAlumno(u);

        if (ok) 
        {
            EmailUtil.enviarCorreoVerificacion(correo, codigo);
            HttpSession session = request.getSession();
            session.setAttribute("correoPendiente", correo);
            response.sendRedirect(request.getContextPath() + "/verificar_alumno.jsp");
        } else 
        {
            request.setAttribute("error", "No se pudo completar el registro, intenta de nuevo.");
            request.setAttribute("correo", correo);
            getServletContext().getRequestDispatcher("/reg_alumno.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
