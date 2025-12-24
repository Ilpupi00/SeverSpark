import com.google.gson.Gson;
import com.google.gson.JsonIOException;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.List;

public class Archivio <T extends Persona> {
    private final String Cartella;
    private final Class<T> classe;
    private final Gson gson;

    public Archivio(String Cartella, Class<T> classe) {
        this.Cartella = Cartella;
        this.classe = classe;
        this.gson = new Gson();
        new File(Cartella).mkdir();
    }
    public synchronized void salva(T persona) {
        File file=new File(Cartella+"/"+persona.getId()+".json");
        try(FileWriter fileWriter = new FileWriter(file)){
            gson.toJson(persona, fileWriter);
        } catch (JsonIOException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    public T leggi(String id){
        File file=new File(Cartella+"/"+id+".json");
        try(FileReader fileReader = new FileReader(file)){
            return gson.fromJson(fileReader, classe);
        }catch(JsonIOException | IOException e){
            e.printStackTrace();
        }
        return null;
    }

    public synchronized boolean elimina(String id){
       File file=new File(Cartella+"/"+id+".json");
       return file.delete();
    }


    public List<T> getLista(Predicate<T> predicate){
        List<T> lista = new ArrayList<>();
        // CORREZIONE: Puntiamo alla cartella, non a un file fantasma "lista.json"
        File folder = new File(Cartella);
        File[] files = folder.listFiles();

        if(files != null){
            for(File file : files){
                if(file.getName().endsWith(".json")){
                    try(Reader reader = new FileReader(file)){
                        T elem = gson.fromJson(reader, classe);
                        // Aggiungiamo solo se rispetta il predicato (o se è nullo lo prendiamo tutti)
                        if(predicate == null || predicate.test(elem)){
                            lista.add(elem);
                        }
                    } catch (JsonIOException | IOException e){
                        e.printStackTrace();
                    }
                }
            }
        }
        return lista; // CORREZIONE: restituiamo la lista, non null
    }

}
