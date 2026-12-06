import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Dnevnik {
    private static final String FAJL="dnevnik.txt";
    private static final DateTimeFormatter vrijeme=DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    public static void upisi(String opis){
        try (PrintWriter pisac=new PrintWriter(new FileWriter(FAJL,true))){
            pisac.println("["+LocalDateTime.now().format(vrijeme)+"] "+opis);
        }  catch (IOException ex){
            System.out.println("Ne mogu upisati u dnevnik: "+ex.getMessage());
        }
    }
}


