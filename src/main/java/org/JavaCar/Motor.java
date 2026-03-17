package org.JavaCar;

public class Motor {
    private String tipus;
    private int potencia;
    String tipusVehicle = "moto";

    public Motor(String tipus, int potencia) {
        this.tipus = tipus;
        this.potencia = potencia;
    }

    public String getTipus() {
        return tipus;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setTipus(String tipus) {
        this.tipus = tipus;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }
}