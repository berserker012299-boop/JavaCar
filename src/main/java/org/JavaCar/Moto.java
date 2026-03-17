package org.JavaCar;

public class Moto extends Vehicle {
    private int cilindrada;

    public void setCilindrada(String matricula, String marca, String modelo, int preuBase, Motor motor, Rodes[] rodes, int cilindrada) {
        super(matricula, marca, modelo, preuBase, motor, rodes);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public int calcularPreu(int dies) {
        return preuBase * dies;
    }
}
