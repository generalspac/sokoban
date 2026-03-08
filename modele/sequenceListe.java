import java.util.*;

class SequenceListe implements InterfaceSequence{
   int element;
    SequenceListe suivant;
    // la tete e a liste
    SequenceListe tete = null;

    // insérer en tête
    void insererTete(int element) {
        SequenceListe nouveau = new SequenceListe();
        nouveau.element = element;
        nouveau.suivant = tete;
        tete = nouveau;
        nbElements++;
    }

    void insererQueue(int element){
       //find the queue
       if(tete==null){
        SequenceListe nouveau = new SequenceListe();
        nouveau.element=element;
        nouveau.suivant=null;
        this.tete=nouveau;
       }
       
       else{
        SequenceListe courant=tete;
        while(courant.suivant!=null){
            courant=courant.suivant;

        }
        SequenceListe nouveau = new SequenceListe();
        nouveau.element=element;
        nouveau.suivant=null;
        courant.suivant=nouveau;

       }
       nbElements++;
        
    }

    int extraireTete(){
        if(tete==null){
            throw new RuntimeException("Séquence vide");
        }
        else{
            SequenceListe courant;
            int element=tete.element;
            courant=tete;
            tete=courant.suivant;
            courant.suivant=null;
            return element;
        }
        nbElements--;
    }

    boolean estVide(){
        return tete==null ;
    }


     public iterateur iterateur() {
        return new iterateurSequenceList(this);
    }

}