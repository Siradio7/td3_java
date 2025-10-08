package vehicule;

public class Velo extends Vehicule {
    public Velo(int vitesseMax) {
        super(vitesseMax);
    }

    @Override
    public void seDeplacer() {
        System.out.println("Je me déplace en vélo");
    }
}
