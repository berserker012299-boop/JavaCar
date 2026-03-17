public class Cotxe extends Vehicle {

    private int nombrePlaces;
    

    public Cotxe(String matricula, String marca, String model, int preuBase, Motor motor, java.util.ArrayList<Roda> rodes, int nombrePlaces) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.nombrePlaces = nombrePlaces;
    }

    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }

    public int calcularPreu(int dies) {
        return preuBase * dies;
    }
}
