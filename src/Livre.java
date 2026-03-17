public class Livre {
    
    // -------Qst1---
    String titre;
    String auteur;
    int nb_Pages;
    double prix;
    boolean prixFixe;

    // Premier constructeur
    public Livre(String titre, String auteur, int nb_Pages) {
        this.titre = titre;
        this.auteur = auteur;
        this.nb_Pages = nb_Pages;
        this.prix = -1;
        this.prixFixe = false;
    }

    // Deuxième constructeur
    public Livre(String titre, String auteur, int nb_Pages, double prix) {
        this.titre = titre;
        this.auteur = auteur;
        this.nb_Pages = nb_Pages;
        this.prix = prix;
        this.prixFixe = true;
    }

   
    // -----Qst2-------
   

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getNb_Pages() {
        return nb_Pages;
    }

    public void setNb_Pages(int nb_Pages) {
        this.nb_Pages = nb_Pages;
    }

    public double getPrix() {
        return prix;
    }

    
    // -----Qst3-----
    
    public void setPrix(double prix) {
        if (!prixFixe) {
            this.prix = prix;
            this.prixFixe = true;
        } else {
            System.out.println("Erreur : le prix a déjà été fixé et ne peut plus être modifié.");
        }
    }

    @Override
    public String toString() {
        String prixAffiche = (prix == -1) ? "Prix pas encore donné" : String.valueOf(prix);
        return "Livre [Titre=" + titre + ", Auteur=" + auteur + 
               ", Nombre de pages=" + nb_Pages + ", Prix=" + prixAffiche + "]";
    }

   
    // -----Qst4-----
   
    public boolean prixFixe() {
        return this.prixFixe;
    }
    
    // -----Qst5-----
    
    public int compare(Livre autreLivre) {
        if (this.nb_Pages == autreLivre.nb_Pages) {
            return 0;
        } else if (this.nb_Pages > autreLivre.nb_Pages) {
            return 1;
        } else {
            return -1;
        }
    }
}
