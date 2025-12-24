public class Tecnici extends Persona{
    private float stipedio;
    private String laboratorio;

    public Tecnici(String id,String nome, String cognome,float stipedio,String laboratorio){
        super(id,nome,cognome);
        this.stipedio=stipedio;
        this.laboratorio=laboratorio;
    }

    public float getStipedio() {return stipedio;}
    public String getLaboratorio() {return laboratorio;}
}
