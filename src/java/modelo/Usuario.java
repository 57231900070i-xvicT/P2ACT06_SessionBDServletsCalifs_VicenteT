package modelo;

import java.sql.Timestamp;

/**
 * Representa un registro de la tabla `usuarios`, la única tabla que maneja
 * autenticación (correo, contraseña, verificación) tanto para docentes como
 * para alumnos. El campo `rol` indica el tipo de cuenta ("Docente" o
 * "Alumno").
 *
 * Para cuentas de docente se usan nombres/apellidoP/apellidoM (capturados en
 * el registro del propio docente). Para cuentas de alumno esos campos no se
 * usan (el nombre real vive en la tabla `alumnos`); en su lugar se usa
 * nlAlumno para enlazar la cuenta con su registro académico correspondiente.
 */
public class Usuario {

    public static final String ROL_DOCENTE = "Docente";
    public static final String ROL_ALUMNO = "Alumno";

    private int idUsuario;
    private String nombres;
    private String apellidoP;
    private String apellidoM;
    private String correo;
    private String contrasena;
    private String rol;
    private String codigoVerificacion;
    private Timestamp expiracionCodigo;
    private boolean correoVerificado;
    private Timestamp fechaCreacion;
    private Integer nlAlumno;

    public Usuario() {
        idUsuario = 0;
        nombres = "";
        apellidoP = "";
        apellidoM = "";
        correo = "";
        contrasena = "";
        rol = "";
        codigoVerificacion = "";
        expiracionCodigo = null;
        correoVerificado = false;
        fechaCreacion = null;
        nlAlumno = null;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidoP + " " + apellidoM;
    }

    public boolean esDocente() {
        return ROL_DOCENTE.equals(rol);
    }

    public boolean esAlumno() {
        return ROL_ALUMNO.equals(rol);
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoP() {
        return apellidoP;
    }

    public void setApellidoP(String apellidoP) {
        this.apellidoP = apellidoP;
    }

    public String getApellidoM() {
        return apellidoM;
    }

    public void setApellidoM(String apellidoM) {
        this.apellidoM = apellidoM;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getCodigoVerificacion() {
        return codigoVerificacion;
    }

    public void setCodigoVerificacion(String codigoVerificacion) {
        this.codigoVerificacion = codigoVerificacion;
    }

    public Timestamp getExpiracionCodigo() {
        return expiracionCodigo;
    }

    public void setExpiracionCodigo(Timestamp expiracionCodigo) {
        this.expiracionCodigo = expiracionCodigo;
    }

    public boolean isCorreoVerificado() {
        return correoVerificado;
    }

    public void setCorreoVerificado(boolean correoVerificado) {
        this.correoVerificado = correoVerificado;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Integer getNlAlumno() {
        return nlAlumno;
    }

    public void setNlAlumno(Integer nlAlumno) {
        this.nlAlumno = nlAlumno;
    }
}
