package vehicule;

public abstract class Vehicule {
    protected int vitesseMax;

    public Vehicule(int vitesseMax) {
        this.vitesseMax = vitesseMax;
    }
    public abstract void seDeplacer();
}
