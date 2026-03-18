
package org.JavaCar;

import java.util.ArrayList;

public class Moto extends Vehicle {
    private int cilindrada;

    public Moto(String matricula, String marca, String modelo, int preuBase, Motor motor, ArrayList<Roda> rodes, int cilindrada) {
        super(matricula, marca, modelo, preuBase, motor, rodes);
        this.cilindrada = cilindrada;
        this.tipusVehicle = tipusVehicle.moto;
    }

    public int getCilindrada() {
        return cilindrada;
    }
    @Override
    public int calcularPreu(int dies) {
        return preuBase * dies;
    }
}
