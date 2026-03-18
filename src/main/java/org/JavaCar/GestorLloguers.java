package org.JavaCar;

import java.util.ArrayList;
import java.util.List;

public class GestorLloguers {
    Controller menu = new Controller();

    /*
     * public int calcularIngresosTotals(Vehicle[] v, int x) {
     * int ingresos = 0;
     * for (int i = 0; i < v.length; i++) {
     * int preuv = v[i].getPreuBase();
     * int ivehicle = x * preuv;
     * ingresos = ingresos + ivehicle;
     * }
     * return ingresos;
     * }
     */
    public static int calcularIngressosTotals(List<Vehicle> v, int x) {
        int ingresos = 0;
        for (int i = 0; i < v.size(); i++) {
            int preuv = v.get(i).getPreuBase();
            int ivehicle = x * preuv;
            ingresos = ingresos + ivehicle;
        }
        return ingresos;
    }

    public static int calcularIngressosTotals(ArrayList<Vehicle> v, int x) {
        int ingresos = 0;
        for (int i = 0; i < v.size(); i++) {
            int preuv = v.get(i).getPreuBase();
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

    public List filtrarPerPreu(List<Vehicle> v, int x) {
        List filtro = new ArrayList<Vehicle>();
        for (int i = 0; i < v.size(); i++) {
            int preuv = v.get(i).getPreuBase();
            if (preuv <= x) {
                filtro.add(v.get(i));
            }
        }
        return filtro;
    }
    public static void mostrarPerPreu(ArrayList<Vehicle> v, int x) {
        ArrayList filtro = new ArrayList<Vehicle>();
        for (int i = 0; i < v.size(); i++) {
            int preuv = v.get(i).getPreuBase();
            if (preuv <= x) {
                v.get(i).showstats();
                filtro.add(v.get(i));
            }
        }
      
    }
    public static void mostrarPerPlaces(ArrayList<Vehicle> v, int x) {
        for (int i = 0; i < v.size(); i++) {
            int preuv = v.get(i).getNumeroPlaces();
            if (preuv <= x) {
                v.get(i).showstats();
                
            }
        }
      
    }
    public static void mostrarPeretiqueta(ArrayList<Vehicle> v, String x) {
        ArrayList filtro = new ArrayList<Vehicle>();
        for (int i = 0; i < v.size(); i++) {
            String preuv = v.get(i).getEtiquetaAmbiental();
            if (preuv == x) {
                v.get(i).showstats();
                
            }
        }
    }
    public static void mostrarPerTipusV(ArrayList<Vehicle> v, String x) {
        Controller menu = new Controller();
        ArrayList filtro = new ArrayList<Vehicle>();
        for (int i = 0; i < v.size(); i++) {
            String preuv = menu.menu.getTipus(v.get(i).getTipusVehicle());
            if (preuv == x) {
                v.get(i).showstats();
            }
        }
      
    }


    public static Vehicle filtrarPerMatricula(ArrayList<Vehicle> v, String x) {
        Vehicle rturn = new Cotxe();

        for (int i = 0; i < v.size(); i++) {
            if (v.get(i).getMatricula() == x) {
                v.get(i).showstats();
                rturn = v.get(i);
            }
        }
        return rturn;
    }
    public static ArrayList borrarPerMatricula(ArrayList<Vehicle> v, String x) {
        
        for (int i = 0; i < v.size(); i++) {
            if (v.get(i).getMatricula() == x) {
               v.remove(i);
            }
        }
        return v;
    }


}
