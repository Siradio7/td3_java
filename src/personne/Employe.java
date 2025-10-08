package personne;

public class Employe extends Personne {
    private double salaire;

    public Employe(String nom, int age, double salaire) {
        super(nom, age);
        this.salaire = salaire;
    }

    public void afficherSalaire() {
        System.out.println("Salaire : " + this.salaire + " €");
    }

    public double getSalaire() {
        return this.salaire;
    }

    public void setSalaire(double salaire) {
        if (salaire < 1200) {
            System.out.println("Le salaire doit être supérieur à 1200€");
            return;
        }

        this.salaire = salaire;
    }

    @Override
    public void travailler() {
        System.out.println("Je travaille comme employé");
    }
}
