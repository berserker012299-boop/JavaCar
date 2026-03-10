package org.JavaCar;

public class Cotxe {
    private String matricula;
    private String marca;
    private String model;
    private int preuBase;
    private int nombrePlaces;
    private String motor;
    private String rodes;

    public Cotxe(String matricula, String marca, String model, int preuBase, int nombrePlaces, String motor, String rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.nombrePlaces = nombrePlaces;
        this.motor = motor;
        this.rodes = rodes;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getMarca() {
        return marca;
    }

    public String getModel() {
        return model;
    }

    public int getPreuBase() {
        return preuBase;
    }

    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public String getMotor() {
        return motor;
    }

    public String getRodes() {
        return rodes;
    }
    public int calcularPreu(int dies) {
        return preuBase * dies;
    }
}
