package personne;

public class Personne {
    private String nom;
    private int age;
    private static int nbPersonnes = 0;

    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
        nbPersonnes++;
    }

    public void sePresenter() {
        System.out.println("Bonjour, je m'appelle " + this.nom + " et j'ai " + age + " ans.");
    }

    public void afficherNbPersonnes() {
        System.out.println(nbPersonnes + " personnes ont été créé.");
    }

    public String getNom() {
        return this.nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("L'âge est négatif");
            return;
        }

        this.age = age;
    }

    public void travailler() {
        System.out.println("Je ne travaille pas");
    }
}
