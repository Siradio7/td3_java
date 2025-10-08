package gestion_bibliotheque;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Utilisateur {
    private String nom;
    private List<Livre> livresEmpruntes;

    public Utilisateur(String nom) {
        this.nom = nom;
        this.livresEmpruntes = new ArrayList<>();
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        if (nom == null) return;

        this.nom = nom;
    }

    public void ajouterLivreEmprunte(Livre livre) {
        if (livre == null) return;

        livresEmpruntes.add(livre);
    }

    public void rendreLivre(String titre) {
        livresEmpruntes.removeIf(livre -> livre.getTitre().equals(titre));
    }
}
