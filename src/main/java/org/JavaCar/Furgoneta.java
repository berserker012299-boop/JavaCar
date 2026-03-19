package org.JavaCar;

import java.util.ArrayList;

public class Furgoneta extends Vehicle{
    private int capacitatCarga;
  
         public Furgoneta(String matricula, String marca, String model, Integer preuBase,Integer nombrePlaces, Integer motor, ArrayList<Roda> rodes
        ) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.capacitatCarga = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Furgoneta(String matricula, String marca, String model, Integer preuBase, Integer motor, ArrayList<Roda> rodes
        ,Integer nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.capacitatCarga = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Furgoneta(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes
        ,int nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.capacitatCarga = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Furgoneta(String matricula, String marca, String model, int preuBase, int nombrePlaces, Motor motor2, Roda[] rodes
               ) {
            super(matricula, marca, model, preuBase, motor2, rodes);
            this.capacitatCarga= nombrePlaces;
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
