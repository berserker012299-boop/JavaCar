package org.JavaCar;

import java.util.ArrayList;

public class GestorLloguers {
    Controller menu = new Controller();

    public int calcularIngresosTotals(Vehicle[] v, int x) {
        int ingresos = 0;
        for (int i = 0; i < v.length; i++) {
            int preuv = v[i].getPreuBase();
            int ivehicle = x * preuv;
            ingresos = ingresos + ivehicle;
        }
        return ingresos;
    }

    public ArrayList filtrarPerPreu(Vehicle[] v, int x) {
        ArrayList filtro = new ArrayList<Vehicle>();
        for (int i = 0; i < v.length; i++) {
            int preuv = v[i].getPreuBase();
            if (preuv <= x) {
                filtro.add(v[i]);
            }
        }
        return filtro;
    }

}
