
package org.JavaCar;

import java.util.ArrayList;

public class Cotxe extends Vehicle {

    private int nombrePlaces;

    public Cotxe(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes, int nombrePlaces) {
        
        this.nombrePlaces = nombrePlaces;
        this.motor = motor;
        this.rodes = rodes;
        this.preuBase = preuBase;
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        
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
