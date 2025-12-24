import static spark.Spark.*;

import java.util.HashMap;
import java.util.Map;

public class serverSpark {
    public static void main(String[] args){
        port(8080);

        get("/homepage",(res,req)->"<h1>Metti la tua rotta nel barra</h1>");


    }
}
