package org.JavaCar;

import java.util.ArrayList;

public abstract class Vehicle implements Llogable{
    MenuController menu = new MenuController();
    protected String matricula;
    protected String marca;
    protected String model;
    protected int preuBase;
    protected Motor motor;
    protected ArrayList<Roda> rodes;
    protected String etiquetaAmbiental;
    
    public Vehicle(String matricula, String marca, String model, int preuBase, Motor motor, ArrayList<Roda> rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motor = motor;
        this.rodes = rodes;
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
