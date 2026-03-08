import java.util.*;

class SequenceTableau implements InterfaceSequence{
    
    
    int NBELEMENTS=1000;
    int tete, queue,nbElements;
    int [] tableau ;
    //par convention , la tete se deplace à gauche et la queue à droite
    //la tete pointe toujours sur la case vide
    //comme lorsqu'on represente visuellement une liste chaînée
    
    //constructeur
    SequenceTableau(){
        //par convention tete et queue sont à 0 au debut
        this.tete=0;
        this.queue=0;
        this.nbElements=0;
        this.tableau = new int [NBELEMENTS];
    }

    void reallocation(){
        int lastCapacity=NBELEMENTS;
        this.NBELEMENTS*=2;
        int [] newTableau = new int[NBELEMENTS]; 
        
        for(int i=0;i<lastCapacity;i++){
            newTableau[i]=this.tableau[i];
        }

        this.tableau = newTableau;
       

    }

    void insererTete(int element){
        if(this.nbElements==NBELEMENTS){
            this.reallocation();
           
        }
        if(nbElements==0){
            this.queue++;
        }
        this.tableau[tete]=element;
        //this.tete=(this.tete - 1) % NBELEMENTS;
        this.nbElements++;
    }
    
    void insererQueue(int element){
         if(this.nbElements==NBELEMENTS){
            this.reallocation();
        }
        this.tableau[queue]=element;
        this.queue=(this.queue + 1) % NBELEMENTS;
        this.nbElements++;

    } 

    int extraireTete(){
        int element=this.tableau[this.tete];
        this.nbElements--;
        this.tete=(this.tete + 1)%NBELEMENTS;
        return  element;
    }
    
    boolean estVide(){
        return this.nbElements==0;
    }


    

    //passons à l'iterateur
    
    public iterateur iterateur() {
        return new iterateurSequenceTableau(this);
    }





}