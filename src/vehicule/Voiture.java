package vehicule;

public class Voiture extends Vehicule {
    public Voiture(int vitesseMax) {
        super(vitesseMax);
    }

    @Override
    public void seDeplacer() {
        System.out.println("Je me déplace en voiture");
    }
}
