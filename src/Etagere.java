public class Etagere {
    
    // -----Qst6-----
    Livre[] livres;
    int capacite;
    int nombreLivres;

    // -----Qst7-----
    // Constructeur pour initialiser l'étagère avec une capacité fixe
    public Etagere(int capacite) {
        this.capacite = capacite;
        this.livres = new Livre[capacite];
        this.nombreLivres = 0;
    }

    // -----Qst8.a-----
    // Donner le nombre de livres que peut contenir l’étagère
    public int getCapacite() {
        return this.capacite;
    }

    // Donner le nombre de livres qu’elle contient
    public int getNombreLivres() {
        return this.nombreLivres;
    }

    // -----Qst8.b-----
    // Ajouter un livre (à la fin de l'étagère, si elle n'est pas pleine)
    public void ajouter(Livre l) {
        if (this.nombreLivres < this.capacite) {
            this.livres[this.nombreLivres] = l;
            this.nombreLivres++;
        } else {
            System.out.println("Erreur : L'étagère est pleine, impossible d'ajouter ce livre.");
        }
    }

    // -----Qst8.c-----
    // Récupérer un livre dont on donne la position (1 = premier livre, donc indice 0)
    public Livre getLivre(int position) {
        if (position >= 1 && position <= this.nombreLivres) {
            return this.livres[position - 1];
        } else {
            System.out.println("Position invalide ou case vide.");
            return null;
        }
    }
    // -----Qst8.d-----
    // Chercher un livre repéré par son titre et son auteur (retourne la position, ou 0 s'il n'y est pas)
    public int chercherLivre(String titre, String auteur) {
        for (int i = 0; i < this.nombreLivres; i++) {
            if (this.livres[i] != null && 
                this.livres[i].getTitre().equals(titre) && 
                this.livres[i].getAuteur().equals(auteur)) {
                return i + 1; // La position commence à 1
            }
        }
        return 0; // Le livre n'est pas sur l'étagère
    }

     // -----Qst8.e-----
    public void supprimer(int position) {

    if (position >= 1 && position <= nombreLivres) {

        // décaler les livres vers la gauche
        for (int i = position - 1; i < nombreLivres - 1; i++) {
            livres[i] = livres[i + 1];
        }

        // supprimer le dernier (devenu inutile)
        livres[nombreLivres - 1] = null;

        // diminuer le nombre de livres
        nombreLivres--;

    } else {
        System.out.println("Position invalide !");
    }
}


}
