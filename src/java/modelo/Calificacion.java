package modelo;

public class Calificacion 
{

    private int NLAlumno;
    private int idMateria;
    private Double p1;
    private Double p2;
    private Double p3;
    private Double promedioFinal;

    // Campos de solo lectura, se llenan con el JOIN para mostrar en la tabla
    private String nombreAlumno;
    private String nombreMateria;

    public Calificacion() 
    {
        NLAlumno = 0;
        idMateria = 0;
        p1 = null;
        p2 = null;
        p3 = null;
        promedioFinal = null;
        nombreAlumno = "";
        nombreMateria = "";
    }

    public int getNLAlumno()
    {
        return NLAlumno;
    }

    public void setNLAlumno(int NLAlumno)
    {
        this.NLAlumno = NLAlumno;
    }

    public int getIdMateria()
    {
        return idMateria;
    }

    public void setIdMateria(int idMateria)
    {
        this.idMateria = idMateria;
    }

    public Double getP1() 
    {
        return p1;
    }

    public void setP1(Double p1) 
    {
        this.p1 = p1;
    }

    public Double getP2() 
    {
        return p2;
    }

    public void setP2(Double p2) 
    {
        this.p2 = p2;
    }

    public Double getP3() 
    {
        return p3;
    }

    public void setP3(Double p3)
    {
        this.p3 = p3;
    }

    public Double getPromedioFinal() 
    {
        return promedioFinal;
    }

    public void setPromedioFinal(Double promedioFinal) 
    {
        this.promedioFinal = promedioFinal;
    }

    public String getNombreAlumno() 
    {
        return nombreAlumno;
    }

    public void setNombreAlumno(String nombreAlumno) 
    {
        this.nombreAlumno = nombreAlumno;
    }

    public String getNombreMateria()
    {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria)
    {
        this.nombreMateria = nombreMateria;
    }
}
