
package org.JavaCar;

import java.util.ArrayList;

public class Cotxe extends Vehicle {
    
    private Integer nombrePlaces;

   
    public Cotxe(){
        nombrePlaces = 0;
    };
    public Cotxe(String matricula, String marca, String model, int preuBase, Motor motor, 
             ArrayList<Roda> rodes,
            String combustible, int nivellEmisionsEuro, boolean hibrid, boolean electric, int autonomiaMinimaKm,
            boolean endollable, String categoriaElectric, int numeroPlaces) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motor = motor;
        this.rodes = rodes;
        this.combustible = combustible;
        this.nivellEmisionsEuro = nivellEmisionsEuro;
        this.hibrid = hibrid;
        this.electric = electric;
        this.autonomiaMinimaKm = autonomiaMinimaKm;
        this.endollable = endollable;
        this.categoriaElectric = categoriaElectric;
        this.numeroPlaces = numeroPlaces;
        this.tipusVehicle = tipusVehicle.cotxe;
        this.calcularEtiqueta();
    }
    public Cotxe(String matricula, String marca, String model, Integer preuBase,Integer nombrePlaces, Integer motor, ArrayList<Roda> rodes
        ) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.nombrePlaces = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Cotxe(String matricula, String marca, String model, Integer preuBase, Integer motor, ArrayList<Roda> rodes
        ,Integer nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.nombrePlaces = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Cotxe(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes
        ,int nombrePlaces) {
            super(matricula, marca, model, preuBase, motor, rodes);
            this.nombrePlaces = nombrePlaces;
            this.tipusVehicle = tipusVehicle.cotxe;
        }
        public Cotxe(String matricula, String marca, String model, int preuBase, int nombrePlaces, Motor motor2, Roda[] rodes
               ) {
            super(matricula, marca, model, preuBase, motor2, rodes);
            this.nombrePlaces= nombrePlaces;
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
