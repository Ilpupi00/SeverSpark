public class Docente extends Persona {
    private String materia;
    private float stipendio;

    public Docente(String id, String nome,String Cognome,String materia, float stipendio) {
        super(id,nome,Cognome);
        this.materia = materia;
        this.stipendio = stipendio;
    }

    public String getMateria() {return materia;}
    public float getStipendio() {return stipendio;}
}
