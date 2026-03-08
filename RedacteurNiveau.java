import java.util.*;
import java.io.*;

class RedacteurNiveau{
    String PATH="writtenLevel.txt";
    PrintStream printStream;
   

    //constructor
    RedacteurNiveau() throws IOException{
        printStream = new PrintStream(PATH);
    }

    void ecrisNiveau(Niveau niveau){
        for(int i=0;i<niveau.lignes;i++){
           printStream.println(niveau.format[i]);
        }

        //ecris le nom
        printStream.print(";");
        printStream.println(niveau.nom);
        //pour l'espace vide entre 2 niveaux
        printStream.println(" ");
    }





}