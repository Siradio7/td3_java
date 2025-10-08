import gestion_bibliotheque.Bibliotheque;
import gestion_bibliotheque.Livre;
//import vehicule.Voiture;
//import vehicule.Velo;
//import personne.Personne;
//import personne.Employe;

public class Main {
    public static void main(String[] args) {
        /*
        System.out.println("=== TEST DES CLASSES PERSONNE ===");

        // Test de la classe Personne
        Personne personne1 = new Personne("Alice", 25);
        personne1.sePresenter();
        personne1.travailler();
        personne1.afficherNbPersonnes();

        // Test des getters/setters
        personne1.setAge(30);
        System.out.println("Nouvel âge : " + personne1.getAge());
        personne1.setAge(-5); // Test validation

        // Test de la classe Employe
        Employe employe1 = new Employe("Bob", 35, 2500.0);
        employe1.sePresenter();
        employe1.travailler();
        employe1.afficherSalaire();
        employe1.afficherNbPersonnes();

        // Test des méthodes d'Employe
        employe1.setSalaire(3000.0);
        employe1.afficherSalaire();
        employe1.setSalaire(1000.0); // Test validation

        System.out.println("\n=== TEST DES CLASSES VEHICULE ===");

        // Test de la classe Voiture
        Voiture voiture1 = new Voiture(180);
        voiture1.seDeplacer();

        // Test de la classe Velo
        Velo velo1 = new Velo(25);
        velo1.seDeplacer();

         */

        System.out.println("\n=== TEST DE LA BIBLIOTHEQUE ===");

        Livre livre1 = new Livre("Le Petit Prince", "Antoine de Saint-Exupéry");
        Livre livre2 = new Livre("1984", "George Orwell");
        Livre livre3 = new Livre("Harry Potter", "J.K. Rowling");

        // Affichage des informations des livres
        System.out.println(livre1);
        System.out.println(livre2);
        System.out.println(livre3);

        Bibliotheque bibliotheque = new Bibliotheque();

        // Ajout des livres à la bibliothèque
        bibliotheque.ajouterLivre(livre1);
        System.out.println("\n--- Livres disponibles ---");
        bibliotheque.afficherLivresDisponibles();

        bibliotheque.ajouterLivre(livre2);
        bibliotheque.ajouterLivre(livre3);

        // Affichage des livres disponibles
        System.out.println("\n--- Livres disponibles ---");
        bibliotheque.afficherLivresDisponibles();

        // Test d'emprunt
        System.out.println("\n--- Test d'emprunt ---");
        Livre livreEmprunte = bibliotheque.emprunterLivre(livre1.getTitre());

        // Affichage des livres disponibles
        bibliotheque.afficherLivresDisponibles();
        // Affichage des emprunts
        System.out.println("\n--- Livres empruntes ---");
        bibliotheque.afficherLivresEmpruntes();

        System.out.println("\n--- Rendu livre ---");
        bibliotheque.rendreLivre(livreEmprunte);
        bibliotheque.afficherLivresDisponibles();

        System.out.println("\n---  Suppression livre ---");
        bibliotheque.supprimerLivre(livre1.getTitre());
        bibliotheque.supprimerLivre(livre2.getTitre());
        bibliotheque.afficherLivresDisponibles();
    }
}