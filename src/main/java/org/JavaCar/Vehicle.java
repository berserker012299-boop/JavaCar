package org.JavaCar;

import java.util.ArrayList;

public abstract class Vehicle implements Llogable {
    Controller menu = new Controller();
    // atributos tester
    protected String matricula;
    protected String marca;
    protected String model;
    protected int preuBase;
    protected Motor motor;
    protected Integer motorint;
    protected Integer rodaint;
    protected ArrayList<Roda> rodes;
    protected Roda[] rodarray;
    // atributos etiqueta
    protected String etiquetaAmbiental;
    protected TipusV tipusVehicle;
    protected String combustible;
    protected int nivellEmisionsEuro;
    protected boolean hibrid;
    protected boolean electric;
    protected int autonomiaMinimaKm;
    protected boolean endollable;
    protected String categoriaElectric;

    protected int numeroPlaces;

    public Vehicle(String matricula, String marca, String model, int preuBase, Motor motor, 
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
    }

    // tester constructor
    public Vehicle() {
    }

    public Vehicle(String matricula, String marca, String model, int preuBase,
            Motor motor, ArrayList<Roda> rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motor = motor;
        this.rodes = rodes;
    }

    public Vehicle(String matricula, String marca, String model, int preuBase,
            int motor, ArrayList<Roda> rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motorint = motor;
        this.rodes = rodes;
    }

    public Vehicle(String matricula, String marca, String model, int preuBase) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;

    }

    public Vehicle(String matricula, String marca, String model, int preuBase, Motor motor2, Roda[] rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motor = motor2;
        this.rodarray = rodes;
    }
    // constructor de verdad

    public void calcularEtiqueta() {
        this.etiquetaAmbiental = "Sense distintiu ambiental";
        if (this.tipusVehicle == tipusVehicle.cotxe || this.tipusVehicle == tipusVehicle.furgoneta) {
            // etiqueta B
            if (this.combustible == "g" && this.nivellEmisionsEuro == 3) {
                this.etiquetaAmbiental = "B";
            }
            if (this.combustible == "d" && this.nivellEmisionsEuro >= 4 && this.nivellEmisionsEuro <= 5) {
                this.etiquetaAmbiental = "B";
            }
            if (this.numeroPlaces > 8) {
                if (this.nivellEmisionsEuro == 4 || this.nivellEmisionsEuro == 5) {
                    this.etiquetaAmbiental = "B";
                }
            }
            // etiqueta C
            if (this.combustible == "g" && this.nivellEmisionsEuro >= 4 && this.nivellEmisionsEuro <= 6) {
                this.etiquetaAmbiental = "C";
            }
            if (this.combustible == "d" && this.nivellEmisionsEuro == 6) {
                this.etiquetaAmbiental = "C";
            }
            if (this.numeroPlaces > 8) {
                if (this.nivellEmisionsEuro == 6) {
                    this.etiquetaAmbiental = "C";
                }
            }
            // etiqueta ECO
            if (this.etiquetaAmbiental == "C") {
                if (this.hibrid == true && this.endollable == true && this.autonomiaMinimaKm < 40) {
                    this.etiquetaAmbiental = "ECO";
                }
                if (this.hibrid == true && this.endollable == false) {
                    this.etiquetaAmbiental = "ECO";
                }

            }
            if (this.combustible == "GN") {
                this.etiquetaAmbiental = "ECO";
            }
            if (this.combustible == "GNC") {
                this.etiquetaAmbiental = "ECO";
            }
            if (this.combustible == "GLP") {
                this.etiquetaAmbiental = "ECO";
            }
            // etiqueta zero
            if (this.hibrid == true && this.endollable == true && this.autonomiaMinimaKm >= 40) {
                this.etiquetaAmbiental = "Z";
            }
            if (this.categoriaElectric == "BEV") {
                this.etiquetaAmbiental = "Z";
            }
            if (this.categoriaElectric == "REEV") {
                this.etiquetaAmbiental = "Z";
            }
            if (this.categoriaElectric == "PHEV") {
                this.etiquetaAmbiental = "Z";
            }
            if (this.combustible == "Pila") {
                this.etiquetaAmbiental = "Z";
            }
        }

        if (this.tipusVehicle == tipusVehicle.moto) {
            if (this.nivellEmisionsEuro == 2) {
                this.etiquetaAmbiental = "B";
            }
            if (this.nivellEmisionsEuro == 4 || this.nivellEmisionsEuro == 3) {
                this.etiquetaAmbiental = "C";
            }
            if (categoriaElectric == "HEV" || categoriaElectric == "PHEV") {
                this.etiquetaAmbiental = "ECO";
            }
            if (categoriaElectric == "HEV" || categoriaElectric == "PHEV" && autonomiaMinimaKm < 40) {
                this.etiquetaAmbiental = "ECO";
            }
            if (categoriaElectric == "HEV" || categoriaElectric == "PHEV" && autonomiaMinimaKm >= 40) {
                this.etiquetaAmbiental = "Z";
            }

        }

    }
    
    public void showstats() {
        menu.menu.show("Modelo:");
        menu.menu.show(this.model);
        menu.menu.show("Marca:");
        menu.menu.show(this.marca);
        menu.menu.show("Precio X Dia:");
        menu.menu.showint(this.preuBase);
        menu.menu.show("Tipo de motor");
        menu.menu.show(motor.getTipus());
        menu.menu.show("Tipo de potencia");
        menu.menu.showint(motor.getPotencia());
        menu.menu.show("Ruedas");
        for (int i = 0; i < rodes.size(); i++) {
            menu.menu.show("Rueda ");menu.menu.showint(i+1);
            menu.menu.show("Diametro");
            menu.menu.showint(rodes.get(i).getDiametre());
            menu.menu.show("Marca");
            menu.menu.show(rodes.get(i).getMarca());
        }
        menu.menu.show("Etiqueta Ambiental:");
        menu.menu.show(this.etiquetaAmbiental);

    }

    public int calcularPreu(int dies) {
        return preuBase * dies;
    }

    public Controller getMenu() {
        return menu;
    }

    public Integer getMotorint() {
        return motorint;
    }

    public Integer getRodaint() {
        return rodaint;
    }

    public Roda[] getRodarray() {
        return rodarray;
    }

    public TipusV getTipusVehicle() {
        return tipusVehicle;
    }

    public String getCombustible() {
        return combustible;
    }

    public int getNivellEmisionsEuro() {
        return nivellEmisionsEuro;
    }

    public boolean isHibrid() {
        return hibrid;
    }

    public boolean isElectric() {
        return electric;
    }

    public int getAutonomiaMinimaKm() {
        return autonomiaMinimaKm;
    }

    public boolean isEndollable() {
        return endollable;
    }

    public String getCategoriaElectric() {
        return categoriaElectric;
    }

    public int getNumeroPlaces() {
        return numeroPlaces;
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
