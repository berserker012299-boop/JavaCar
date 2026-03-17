package org.JavaCar;

import java.util.ArrayList;

public abstract class Vehicle implements Llogable{
    protected String matricula;
    protected String marca;
    protected String modelo;
    protected int preuBase;
    protected Motor motor;
    protected ArrayList<Roda> rodes;
    protected String etiquetaAmbiental;

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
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

    public Vehicle(String matricula, String marca, String modelo, int preuBase, Motor motor, ArrayList<Roda> rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.preuBase = preuBase;
        this.motor = motor;
        this.rodes = rodes;
    }

    
    


}
