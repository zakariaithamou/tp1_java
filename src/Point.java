public class Point {
    char nom ;
    double abscisse ;

    // Voici le CONSTRUCTEUR (même nom que la classe, pas de void)
    public Point(char nom, double abscisse) {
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
