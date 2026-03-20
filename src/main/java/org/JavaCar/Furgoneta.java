package org.JavaCar;

import java.util.ArrayList;

public class Furgoneta extends Vehicle {

    private int capacitatCarga;

    public Furgoneta(String matricula, String marca, String model, double preuBase, Motor motor, 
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
        this.tipusVehicle = TipusV.furgoneta;
        this.calcularEtiqueta();
    }

    public Furgoneta(String matricula, String marca, String model, double preuBase, Integer nombrePlaces, Integer motor, ArrayList<Roda> rodes) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.capacitatCarga = nombrePlaces;
        this.tipusVehicle = TipusV.furgoneta;
    }

    public Furgoneta(String matricula, String marca, String model, double preuBase, Integer motor, ArrayList<Roda> rodes, Integer nombrePlaces) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.capacitatCarga = nombrePlaces;
        this.tipusVehicle = TipusV.furgoneta;
    }

    public Furgoneta(String matricula, String marca, String model, double preuBase, Motor motor, ArrayList<Roda> rodes, int nombrePlaces) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.capacitatCarga = nombrePlaces;
        this.tipusVehicle = TipusV.furgoneta;
    }

    public Furgoneta(String matricula, String marca, String model, double preuBase, int nombrePlaces, Motor motor2, Roda[] rodes) {
        super(matricula, marca, model, preuBase, motor2, rodes);
        this.capacitatCarga = nombrePlaces;
        this.tipusVehicle = TipusV.furgoneta;
    }

    public int getCapacitatCarga() {
        return capacitatCarga;
    }

    public void setCapacitatCarga(int capacitatCarga) {
        this.capacitatCarga = capacitatCarga;
    }

    @Override
    public double calcularPreu(double dies) {
        if (this.capacitatCarga > 1000) {
            return (preuBase * dies) + (10 * dies);
        } else {
            return preuBase * dies;
        }
    }
}