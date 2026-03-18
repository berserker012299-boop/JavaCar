package org.JavaCar;

import java.util.ArrayList;

public class Furgoneta extends Vehicle{
    private int capacitatCarga;
  
        public Furgoneta(String matricula, String marca, String model, int preuBase, int motor, ArrayList<Roda> rodes,
        Integer nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.capacitatCarga = nombrePlaces;
            this.tipusVehicle = tipusVehicle.furgoneta;
        }
        public Furgoneta(String matricula, String marca, String model, int preuBase, int motor, ArrayList<Roda> rodes) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.tipusVehicle = tipusVehicle.furgoneta;
        }
        public Furgoneta(String matricula, String marca, String model, int preuBase) {
            super(matricula, marca, model, preuBase);
            this.tipusVehicle = tipusVehicle.furgoneta;
        }
        
        
        public Furgoneta(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes) {
            super(matricula, marca, model, preuBase, motor, rodes);
            
            this.tipusVehicle = tipusVehicle.cotxe;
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
