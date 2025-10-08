package gestion_bibliotheque;

public class Livre {
    private String titre;
    private String auteur;
    private boolean disponible;

    public Livre(String titre, String auteur) {
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = true;
    }

    public String getTitre() {
        return this.titre;
    }

    public void setTitre(String titre) {
        if (titre == null) return;

        this.titre = titre;
    }

    public String getAuteur() {
        return this.auteur;
    }

    public void setAuteur(String auteur) {
        if (auteur == null) return;

        this.auteur = auteur;
    }

    public boolean estDisponible() {
        return this.disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return this.titre + " de " + this.auteur;
    }
}
