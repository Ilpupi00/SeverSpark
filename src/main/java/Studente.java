public class Studente extends Persona{
    private int matricola;
    private String corso;

    public Studente(String id,String nome, String cognome, int matricola, String corso){
        super(id,nome,cognome);
        this.matricola = matricola;
        this.corso = corso;
    }

    public int getMatricola(){return matricola;}
    public String getCorso(){return corso;}
}
