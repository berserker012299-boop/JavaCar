
package org.JavaCar;
public class Cotxe extends Vehicle {

    private int nombrePlaces;

    public Cotxe(String matricula, String marca, String modelo, int preuBase, Motor motor, Rodes[] rodes, int nombrePlaces) {
        super(matricula, marca, modelo, preuBase, motor, rodes);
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
