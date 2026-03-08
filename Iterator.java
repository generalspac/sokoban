interface iterateur{
    boolean aProchain();
    int prochain();
    void supprime();

}

class iterateurSequenceTableau implements iterateur{
    SequenceTableau seq;
    private int courant;
    private boolean canRemove;
    //constructeur
    iterateurSequenceTableau(SequenceTableau seq){
        this.courant=0;
        this.canRemove=false;
        this.seq=seq;

    }
    
    public boolean aProchain(){
        return this.courant<this.seq.nbElements;
    }

    public int prochain(){
        int element = this.seq.tableau[courant];
        this.courant++;
        this.canRemove=true;
        return element;
    }
   
    public void supprime(){
        if(!this.canRemove) throw new IllegalStateException();
        //suppression
        for(int i=this.courant-1;i<this.seq.nbElements-1;i++){
            this.seq.tableau[i]=this.seq.tableau[i+1];
        }
        
        this.seq.nbElements--;
        this.canRemove=false;
    }
}


class iterateurSequenceList implements iterateur{
    SequenceListe seq;
    SequenceListe courant;
    SequenceListe precedent;
    boolean canRemove;

    //constructeur
    iterateurSequenceList(SequenceListe seq){
        this.seq=seq;
        this.courant=seq.tete;
        this.precedent=null;
        this.canRemove=false;
    }


     public boolean aProchain(){
        return courant.suivant !=null;
    }

    public int prochain(){
        int element = this.courant.element;
        this.precedent=this.courant;
        this.courant=this.courant.suivant;
        this.canRemove=true;
        return element;
    }
   
    public void supprime(){
        if(!this.canRemove) throw new IllegalStateException();
        //suppression en tête
        if(this.courant==seq.tete){
           this.seq.extraireTete();
           this.courant=seq.tete;
        }
        else{
            SequenceListe actual=this.precedent;
            this.precedent.suivant=this.courant.suivant;
            this.precedent = this.courant;
            this.courant=this.courant.suivant;
            this.precedent=null;
            this.precedent=actual;
        }
        
      
        this.canRemove=false;
    }





}