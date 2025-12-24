import java.io.Serializable;

public abstract class Persona implements Serializable {
    protected String id;
    protected String  nome;
    protected String cognome;

    public Persona(String id, String nome, String cognome) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
    }

    public String getId() {return id;}
    public String getNome() {return nome;}
    public String getCognome() {return cognome;}
}
