package modelo;

public class Materia {

    private int id;
    private String nombreMateria;

    public Materia() {
        id = 0;
        nombreMateria = "";
    }

    public Materia(int id, String nombreMateria) {
        this.id = id;
        this.nombreMateria = nombreMateria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreMateria() {
        return nombreMateria;
    }

    public void setNombreMateria(String nombreMateria) {
        this.nombreMateria = nombreMateria;
    }
}
