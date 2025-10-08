package gestion_bibliotheque;

import java.util.ArrayList;
import java.util.List;

public class Bibliotheque {
    private List<Livre> listeLivres;

    public Bibliotheque() {
        this.listeLivres = new ArrayList<>();
    }

    public Livre emprunterLivre(String titre) {
        Livre livreEmprunte = null;

        for (int i = 0; i < listeLivres.size(); i++) {
            Livre livre = listeLivres.get(i);

            if (livre.getTitre().equals(titre)) {
                if (!livre.estDisponible()) {
                    System.out.println("Désolé le livre n'est pas disponible");
                    return livreEmprunte;
                }

                livreEmprunte = livre;
                livre.setDisponible(false);
                listeLivres.set(i, livre);
                break;
            }
        }

        return livreEmprunte;
    }

    public void rendreLivre(Livre livreRendu) {
        if (livreRendu == null) return;

        for (int i = 0; i < listeLivres.size(); i++) {
            Livre livre = listeLivres.get(i);

            if (livre.getTitre().equals(livreRendu.getTitre())) {
                livre.setDisponible(true);
                listeLivres.set(i, livre);
                break;
            }
        }
    }

    public void afficherLivresDisponibles() {
        for (Livre livre : listeLivres) {
            if (livre.estDisponible()) {
                System.out.println(livre + " est disponible");
            }
        }
    }

    public void afficherLivresEmpruntes() {
        for (Livre livre : listeLivres) {
            if (!livre.estDisponible()) {
                System.out.println(livre + " n'est pas disponible");
            }
        }
    }

    public List<Livre> getListeLivres() {
        return this.listeLivres;
    }

    public void ajouterLivre(Livre livre) {
        if (livre == null) return;
        listeLivres.add(livre);
    }

    public void supprimerLivre(String titre) {
        listeLivres.removeIf(livre -> livre.getTitre().equals(titre));
    }
}
