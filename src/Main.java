//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    /*
    public static void main(String[] args) {

        Personne Personne1 = new Personne();

        Personne1.initialiser("ABC2200", "Aithamou", "ZIKO", "aithamouzakaria0@email.com", 22);

        System.out.println("Informations de la personne");

        Personne1.afficherPersonne();
    }
    */

    public static void main(String[] args) {

        Point mon1erPoint = new Point('A', 2.9);
        mon1erPoint.afficherPoint();
        mon1erPoint.translate(4);
        mon1erPoint.afficherPoint();
        
        Point mon2emePoint = new Point(mon1erPoint.nom, mon1erPoint.abscisse);

        System.out.println("2-eme point:");
        mon2emePoint.afficherPoint();
    }
    
    
}