
package org.JavaCar;

import java.util.ArrayList;

public class Cotxe extends Vehicle {
    
    private Integer nombrePlaces;

   
    public Cotxe(){
        nombrePlaces = 0;
    };

    public Cotxe(String matricula, String marca, String model, int preuBase, int motor, ArrayList<Roda> rodes,
        int nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.nombrePlaces = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Cotxe(String matricula, String marca, String model, int preuBase, int motor, ArrayList<Roda> rodes) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Cotxe(String matricula, String marca, String model, int preuBase) {
            super(matricula, marca, model, preuBase);
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        
        
        public Cotxe(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes,
                Integer nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.nombrePlaces = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Cotxe(String matricula, String marca, String model, int preuBase, int motor, Motor motor2, Roda[] rodes
               ) {
            super(matricula, marca, model, preuBase, motor, motor2, rodes);
            
            this.tipusVehicle = tipusVehicle.cotxe;
        }

    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public void setNombrePlaces(int nombrePlaces) {
        this.nombrePlaces = nombrePlaces;
    }
    @Override
    public int calcularPreu(int dies) {
        return preuBase * dies;
    }
}
