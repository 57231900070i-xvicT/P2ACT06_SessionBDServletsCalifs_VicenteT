package control;

import doa.DAOUsuario;
import modelo.Usuario;
import util.CodigoUtil;
import util.EmailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;


@WebServlet("/SVerificar")
public class Servlet_Verificar extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession();
        if (session.getAttribute("correoPendiente") == null) 
        {
            response.sendRedirect(request.getContextPath() + "/SRegistro");
            return;
        }

        leerFlash(session, request);
        getServletContext().getRequestDispatcher("/verificar.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession();
        String correo = (String) session.getAttribute("correoPendiente");

        if (correo == null) 
        {
            response.sendRedirect(request.getContextPath() + "/SRegistro");
            return;
        }

        DAOUsuario dao = new DAOUsuario();
        String accion = request.getParameter("accion");

        if ("Reenviar".equals(accion)) 
        {
            String nuevoCodigo = CodigoUtil.generarCodigo();
            dao.actualizarCodigo(correo, nuevoCodigo, CodigoUtil.calcularExpiracion());
            EmailUtil.enviarCorreoVerificacion(correo, nuevoCodigo);
            session.setAttribute("flashMensaje", "Se envió un nuevo código a tu correo.");
            response.sendRedirect(request.getContextPath() + "/SVerificar");
            return;
        }

        String codigoIngresado = request.getParameter("tfCodigo");
        Usuario u = dao.buscarPorCorreo(correo);

        if (u == null) 
        {
            response.sendRedirect(request.getContextPath() + "/SRegistro");
            return;
        }

        if (!CodigoUtil.esVigente(u.getExpiracionCodigo())) 
        {
            request.setAttribute("error", "El código venció. Solicita uno nuevo.");
            getServletContext().getRequestDispatcher("/verificar.jsp").forward(request, response);
            return;
        }

        if (codigoIngresado == null || !codigoIngresado.equals(u.getCodigoVerificacion())) 
        {
            request.setAttribute("error", "El código ingresado es incorrecto.");
            getServletContext().getRequestDispatcher("/verificar.jsp").forward(request, response);
            return;
        }

        dao.verificarCorreo(correo);
        session.removeAttribute("correoPendiente");
        session.setAttribute("flashMensaje", "¡Correo verificado! Ya puedes iniciar sesión.");
        response.sendRedirect(request.getContextPath() + "/SLogin");
    }

    private void leerFlash(HttpSession session, HttpServletRequest request) 
    {
        Object mensaje = session.getAttribute("flashMensaje");
        if (mensaje != null)
        {
            request.setAttribute("mensaje", mensaje);
            session.removeAttribute("flashMensaje");
        }
    }
}
