package org.JavaCar;

import java.util.ArrayList;

public class Furgoneta extends Vehicle{
    private int capacitatCarga;
  
    public Furgoneta(String matricula, String marca, String model, int preuBase, Motor motor,  ArrayList<Roda> rodes, int capacitatCarga) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.capacitatCarga = capacitatCarga;
        this.tipusVehicle = tipusVehicle.furgoneta;
    }

    public int getCapacitatCarga() {
        return capacitatCarga;
    }

    public void setCapacitatCarga(int capacitatCarga) {
        this.capacitatCarga = capacitatCarga;
    }
    @Override
    public int calcularPreu(int dies) {
        return preuBase * dies;
    }
}
