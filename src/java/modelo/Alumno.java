package modelo;

public class Alumno 
{

    private int NL;
    private String nombres;
    private String apellidoP;
    private String apellidoM;
    private String correo;

    public Alumno() 
    {
        NL = 0;
        nombres = "";
        apellidoP = "";
        apellidoM = "";
        correo = "";
    }

    public String getNombreCompleto() 
    {
        return nombres + " " + apellidoP + " " + apellidoM;
    }

    public int getNL() 
    {
        return NL;
    }

    public void setNL(int NL) 
    {
        this.NL = NL;
    }

    public String getNombres() 
    {
        return nombres;
    }

    public void setNombres(String nombres) 
    {
        this.nombres = nombres;
    }

    public String getApellidoP() 
    {
        return apellidoP;
    }

    public void setApellidoP(String apellidoP) 
    {
        this.apellidoP = apellidoP;
    }

    public String getApellidoM() 
    {
        return apellidoM;
    }

    public void setApellidoM(String apellidoM) 
    {
        this.apellidoM = apellidoM;
    }

    public String getCorreo() 
    {
        return correo;
    }

    public void setCorreo(String correo) 
    {
        this.correo = correo;
    }
}
