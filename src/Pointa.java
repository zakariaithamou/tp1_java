public class Pointa {
    char nom ;
    double abscisse ;



    public Pointa(char nom, double abscisse) {
        this.nom = nom;
        this.abscisse = abscisse;
    }

    public void afficherPoint() {
    System.out.println("Nom : "+ this.nom);
    System.out.println("Abscisse : "+ this.abscisse) ;
    }
    
    public void translate(double valeurD_taranslation) {
        this.abscisse += valeurD_taranslation ;
    }

   
     

}
