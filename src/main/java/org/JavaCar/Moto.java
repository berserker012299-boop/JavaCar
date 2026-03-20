package org.JavaCar;

import java.util.ArrayList;

public class Moto extends Vehicle {

    private int cilindrada;

    public Moto(String matricula, String marca, String model, double preuBase, Motor motor, 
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
        this.tipusVehicle = TipusV.moto;
        this.calcularEtiqueta();
    }

    public Moto(String matricula, String marca, String model, double preuBase, Integer nombrePlaces, Integer motor, ArrayList<Roda> rodes) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.cilindrada = nombrePlaces;
        this.tipusVehicle = TipusV.moto;
    }

    public Moto(String matricula, String marca, String model, double preuBase, Integer motor, ArrayList<Roda> rodes, Integer nombrePlaces) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.cilindrada = nombrePlaces;
        this.tipusVehicle = TipusV.moto;
    }

    public Moto(String matricula, String marca, String model, double preuBase, Motor motor, ArrayList<Roda> rodes, int nombrePlaces) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.cilindrada = nombrePlaces;
        this.tipusVehicle = TipusV.moto;
    }

    public Moto(String matricula, String marca, String model, double preuBase, int nombrePlaces, Motor motor2, Roda[] rodes) {
        super(matricula, marca, model, preuBase, motor2, rodes);
        this.cilindrada = nombrePlaces;
        this.tipusVehicle = TipusV.moto;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public double calcularPreu(double dies) {
        if (this.cilindrada > 500) {
            return (preuBase * dies) + (5*dies) ;
        } else {
            return preuBase * dies;
        }
    }
}