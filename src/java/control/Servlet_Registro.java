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


@WebServlet("/SRegistro")
public class Servlet_Registro extends HttpServlet 

{

    private static final String DOCENTE = "Docente";
    private static final String ALUMNO = "Alumno";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        boolean docenteExiste = new DAOUsuario().existeDocente();
        String tipo = request.getParameter("tipo");
        String tipoSel = ALUMNO.equalsIgnoreCase(tipo) ? ALUMNO : DOCENTE;
        if (docenteExiste) 
        {
            tipoSel = ALUMNO;
        }

        request.setAttribute("docenteExiste", docenteExiste);
        request.setAttribute("tipoSel", tipoSel);
        getServletContext().getRequestDispatcher("/registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        boolean docenteExiste = new DAOUsuario().existeDocente();
        request.setAttribute("docenteExiste", docenteExiste);

        String tipo = request.getParameter("tipo");
        if (docenteExiste) 
        {
            tipo = ALUMNO;
        }
        String correo = request.getParameter("tfCorreo");
        String password = request.getParameter("tfPassword");

        request.setAttribute("tipoSel", ALUMNO.equals(tipo) ? ALUMNO : DOCENTE);

        if (correo == null || correo.isBlank() || password == null || password.isBlank()) 
        {
            request.setAttribute("error", "Completa todos los campos.");
            getServletContext().getRequestDispatcher("/registro.jsp").forward(request, response);
            return;
        }

        boolean ok;
        if (ALUMNO.equals(tipo))
        {
            ok = registrarAlumno(request, correo, password);
        } else 
        {
            ok = registrarDocente(request, correo, password);
        }

        if (ok) 
        {
            HttpSession session = request.getSession();
            session.setAttribute("correoPendiente", correo);
            response.sendRedirect(request.getContextPath() + "/SVerificar");
        } else 
        {
            getServletContext().getRequestDispatcher("/registro.jsp").forward(request, response);
        }
    }

    private boolean registrarDocente(HttpServletRequest request, String correo, String password) {
        DAOUsuario dao = new DAOUsuario();

        if (dao.existeDocente()) 
        {
            request.setAttribute("error", "Ya existe un docente registrado en el sistema. No se permiten más cuentas de docente.");
            return false;
        }

        String nombres = request.getParameter("tfNombres");
        String apellidoP = request.getParameter("tfApellidoP");
        String apellidoM = request.getParameter("tfApellidoM");

        if (nombres == null || nombres.isBlank() || apellidoP == null || apellidoP.isBlank()
                || apellidoM == null || apellidoM.isBlank()) 
        {
            request.setAttribute("error", "Completa todos los campos.");
            return false;
        }

        Usuario existente = dao.buscarPorCorreo(correo);
        if (existente != null) 
        {
            if (existente.isCorreoVerificado()) 
            {
                request.setAttribute("error", "Ese correo ya está registrado.");
                return false;
            }

            // Quedó a medias en un registro anterior (nunca verificó): se le
            // reenvía un código nuevo en vez de bloquearlo con "ya existe".
            return reenviarVerificacionPendiente(dao, correo);
        }

        Usuario u = new Usuario();
        u.setNombres(nombres);
        u.setApellidoP(apellidoP);
        u.setApellidoM(apellidoM);
        u.setCorreo(correo);
        u.setContrasena(PasswordUtil.encriptar(password));

        String codigo = CodigoUtil.generarCodigo();
        u.setCodigoVerificacion(codigo);
        u.setExpiracionCodigo(CodigoUtil.calcularExpiracion());

        if (dao.registrarDocente(u)) 
        {
            EmailUtil.enviarCorreoVerificacion(correo, codigo);
            return true;
        }
        request.setAttribute("error", "No se pudo completar el registro, intenta de nuevo.");
        return false;
    }

    private boolean registrarAlumno(HttpServletRequest request, String correo, String password) 
    {
        DAOAlumno daoAlumno = new DAOAlumno();
        Alumno alumnoAcademico = daoAlumno.buscarPorCorreo(correo);

        if (alumnoAcademico == null) 
        {
            request.setAttribute("error",
                    "Ese correo no ha sido registrado previamente por un docente. "
                    + "Pide a tu docente que te dé de alta antes de registrarte.");
            return false;
        }

        DAOUsuario daoUsuario = new DAOUsuario();
        Usuario existente = daoUsuario.buscarPorCorreo(correo);

        if (existente != null) 
        {
            if (existente.isCorreoVerificado()) 
            {
                request.setAttribute("error", "Ya existe una cuenta con ese correo. Inicia sesión.");
                return false;
            }

            // Se registró antes pero nunca verificó su correo: se le reenvía un
            // código nuevo en vez de bloquearlo con "ya existe una cuenta".
            return reenviarVerificacionPendiente(daoUsuario, correo);
        }

        Usuario u = new Usuario();
        u.setCorreo(correo);
        u.setContrasena(PasswordUtil.encriptar(password));
        u.setNlAlumno(alumnoAcademico.getNL());

        String codigo = CodigoUtil.generarCodigo();
        u.setCodigoVerificacion(codigo);
        u.setExpiracionCodigo(CodigoUtil.calcularExpiracion());

        if (daoUsuario.registrarAlumno(u)) 
        {
            EmailUtil.enviarCorreoVerificacion(correo, codigo);
            return true;
        }
        request.setAttribute("error", "No se pudo completar el registro, intenta de nuevo.");
        return false;
    }
    
    private boolean reenviarVerificacionPendiente(DAOUsuario dao, String correo) 
    {
        String codigo = CodigoUtil.generarCodigo();
        dao.actualizarCodigo(correo, codigo, CodigoUtil.calcularExpiracion());
        EmailUtil.enviarCorreoVerificacion(correo, codigo);
        return true;
    }
}
