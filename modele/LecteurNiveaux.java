import java.util.*;
import java.io.*;

class LecteurNiveaux{
    //convention for the filename
    String FILENAME="LEVEL.txt"; //ça serait mieux si je passe ça en argument
    int niveau;
    
   FileInputStream f;
   InputStreamReader octetsCaracters;
   BufferedReader readCaracters;

   //constructor
    LecteurNiveaux() throws IOException {
        f = new FileInputStream(FILENAME);
        octetsCaracters = new InputStreamReader(f);
        readCaracters = new BufferedReader(octetsCaracters);
    }


    //methods
    Niveau LisProchaiNiveau(){
        int nbLignes, nbColonnes;
        String nom, readLine;
        char caracter;
        List<String> tmp = new ArrayList<>();
        

        //reading the line then for each character , putting it value at the part in matrix
        try{
             readLine=this.readCaracters.readLine();
        }
       catch (IOException e) {
            return null;
        }
       
        

        while(readLine!=null && !readLine.trim().isEmpty()){
            tmp.add(readLine);
            
            try{
                 readLine=readCaracters.readLine();
            }
            
            catch (IOException e) {
            return null;
            }
            
           

        }
        if(readLine==null) return null;
       
        nbLignes=tmp.size()-1; //because the last line is for the name of the level
        /*pour le calcul suivant , j'ai copié via chatgpt
        car je ne voulais pas ecrire une boucle de recherche du max*/
        nbColonnes= tmp.stream()
                   .mapToInt(String::length)
                   .max()
                   .orElse(0);
;
        nom=tmp.get(nbLignes); 
        nom=nom.substring(1,nom.length());
        
        //constructing   the level object
        
        //creation de l'objet niveau
        Niveau level = new Niveau(nbLignes,nbColonnes);

        level.fixeNom(nom);

        
        for(int i=0; i<nbLignes;i++ ){
            
            readLine=tmp.get(i);
            for (int j=0;j<readLine.length();j++){

                switch(readLine.charAt(j)){
                    case '#':level.ajouteMur(i,j);
                        break;
                    case ' ': level.videCase(i,j);
                        break;
                    case '$':level.ajouteCaisse(i,j);
                        break;
                    case '@':level.ajoutePousseur(i,j);
                        break;
                    case '.': level.ajouteBut(i,j);
                        break;
                    case '+': level.ajoutePousseur(i,j); level.ajouteBut(i,j); break;
                    case '*': level.ajouteCaisse(i,j); level.ajouteBut(i,j); break;
                    default:
                        System.out.println("UNKNOWN CHARACTER "+ readLine.charAt(j));
                        return null;
                    }

            }
            
     }

    return level;

    }


}