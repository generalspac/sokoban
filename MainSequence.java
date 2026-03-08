import java.util.*;
import java.util.LinkedList;

//pas besoin de ça 
//c'est juste pour tester les sequences

class MainSequence{

    public static void main(String [] args){

       //tests pour la sequences de tableau
       SequenceTableau tableau = new SequenceTableau();
       System.out.println("la sequence est vide : "+tableau.estVide());
       tableau.insererTete(1);
       tableau.insererQueue(2);
       System.out.println("le nombre d'elements est : " + tableau.nbElements);
       System.out.println("la sequence est vide : "+tableau.estVide());
       while (!(tableau.estVide())){
          System.out.println("la valeur en tete est : "+tableau.extraireTete());
       }
       System.out.println("la sequence est vide : "+tableau.estVide());
        System.out.println("le nombre d'elements est : " + tableau.nbElements);
     
      //tests pour la liste de sequence

        SequenceListe sequence= new SequenceListe();
        for (int i=0 ; i<3 ; i++){
            sequence.insererTete(i);
        }
        for (int k=3 ; k<6 ; k++){
            sequence.insererQueue(k);
        }
        while(!(sequence.estVide())){
            System.out.println(" la tete est : "+sequence.extraireTete());
        }


    }





}