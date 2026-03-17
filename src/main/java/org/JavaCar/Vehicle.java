package org.JavaCar;

import java.util.ArrayList;

public abstract class Vehicle {
    // atributos tester
    protected String matricula;
    protected String marca;
    protected String model;
    protected int preuBase;
    protected Motor motor;
    protected ArrayList<Roda> rodes;
    // atributos etiqueta
    protected String etiquetaAmbiental;
    protected TipusV tipusVehicle;
    protected int nivell;
    protected int nivellEmisionsEuro;
    protected boolean hibrid;
    protected int autonomiaMinimaKm;
    protected boolean endollable;
    protected boolean electric;
    protected boolean pilaCombustible;
    
    //tester constructor
    public Vehicle(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes) {
        this.matricula = matricula;
            this.marca = marca;
            this.model = model;
            this.preuBase = preuBase;
            this.motor = motor;
            this.rodes = rodes;
        }
        //constructor de verdad
        public Vehicle(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes,
                String etiquetaAmbiental, TipusV tipusVehicle, int nivell, int nivellEmisionsEuro, boolean hibrid,
                int autonomiaMinimaKm, boolean endollable, boolean electric, boolean pilaCombustible) {
            this.matricula = matricula;
            this.marca = marca;
            this.model = model;
            this.preuBase = preuBase;
            this.motor = motor;
            this.rodes = rodes;
            this.etiquetaAmbiental = etiquetaAmbiental;
            this.tipusVehicle = tipusVehicle;
            this.nivell = nivell;
            this.nivellEmisionsEuro = nivellEmisionsEuro;
            this.hibrid = hibrid;
            this.autonomiaMinimaKm = autonomiaMinimaKm;
            this.endollable = endollable;
            this.electric = electric;
            this.pilaCombustible = pilaCombustible;
        }
        
    public void calcularEtiqueta() {



    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return model;
    }

    public String getModel() {
        return model;
    }

    public int getPreuBase() {
        return preuBase;
    }

    public Motor getMotor() {
        return motor;
    }

    public ArrayList<Roda> getRodes() {
        return rodes;
    }

    public String getEtiquetaAmbiental() {
        return etiquetaAmbiental;
    }

}
