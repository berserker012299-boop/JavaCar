
package org.JavaCar;

import java.util.ArrayList;

public class Moto extends Vehicle {
    private int cilindrada;

    public Moto(String matricula, String marca, String model, int preuBase, int motor, ArrayList<Roda> rodes,
        Integer nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.cilindrada = nombrePlaces;
            this.tipusVehicle = tipusVehicle.furgoneta;
        }
        public Moto(String matricula, String marca, String model, int preuBase, int motor, ArrayList<Roda> rodes) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.tipusVehicle = tipusVehicle.furgoneta;
        }
        public Moto(String matricula, String marca, String model, int preuBase) {
            super(matricula, marca, model, preuBase);
            this.tipusVehicle = tipusVehicle.furgoneta;
        }
        
        
        public Moto(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes) {
            super(matricula, marca, model, preuBase, motor, rodes);
            
            this.tipusVehicle = tipusVehicle.cotxe;
        }


    public int getCilindrada() {
        return cilindrada;
    }
    @Override
    public int calcularPreu(int dies) {
        return preuBase * dies;
    }
}
