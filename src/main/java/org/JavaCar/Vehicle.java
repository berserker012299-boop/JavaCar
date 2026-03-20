package org.JavaCar;

import java.util.ArrayList;

public abstract class Vehicle implements Llogable {
    Controller menu = new Controller();

    // atributos tester
    protected String matricula;
    protected String marca;
    protected String model;
    protected double preuBase;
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

    public Vehicle(String matricula, String marca, String model, double preuBase, Motor motor,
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

    public Vehicle(String matricula, String marca, String model, double preuBase,
                   Motor motor, ArrayList<Roda> rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motor = motor;
        this.rodes = rodes;
    }

    public Vehicle(String matricula, String marca, String model, double preuBase,
                   int motor, ArrayList<Roda> rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motorint = motor;
        this.rodes = rodes;
    }

    public Vehicle(String matricula, String marca, String model, double preuBase) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
    }

    public Vehicle(String matricula, String marca, String model, double preuBase, Motor motor2, Roda[] rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.model = model;
        this.preuBase = preuBase;
        this.motor = motor2;
        this.rodarray = rodes;
    }

    // cálculo etiqueta
    public void calcularEtiqueta() {
        this.etiquetaAmbiental = "Sense distintiu ambiental";

        if (this.tipusVehicle == TipusV.cotxe || this.tipusVehicle == TipusV.furgoneta) {

            if (this.combustible.equals("g") && this.nivellEmisionsEuro == 3) {
                this.etiquetaAmbiental = "B";
            }
            if (this.combustible.equals("d") && this.nivellEmisionsEuro >= 4 && this.nivellEmisionsEuro <= 5) {
                this.etiquetaAmbiental = "B";
            }
            if (this.numeroPlaces > 8) {
                if (this.nivellEmisionsEuro == 4 || this.nivellEmisionsEuro == 5) {
                    this.etiquetaAmbiental = "B";
                }
            }

            if (this.combustible.equals("g") && this.nivellEmisionsEuro >= 4 && this.nivellEmisionsEuro <= 6) {
                this.etiquetaAmbiental = "C";
            }
            if (this.combustible.equals("d") && this.nivellEmisionsEuro == 6) {
                this.etiquetaAmbiental = "C";
            }
            if (this.numeroPlaces > 8) {
                if (this.nivellEmisionsEuro == 6) {
                    this.etiquetaAmbiental = "C";
                }
            }

            if (this.etiquetaAmbiental.equals("C")) {
                if (this.hibrid == true && this.endollable == true && this.autonomiaMinimaKm < 40) {
                    this.etiquetaAmbiental = "ECO";
                }
                if (this.hibrid == true && this.endollable == false) {
                    this.etiquetaAmbiental = "ECO";
                }
            }

            if (this.combustible.equals("GN")|| this.combustible.equals("GNC") || this.combustible.equals("GLP")) {
                this.etiquetaAmbiental = "ECO";
            }

            if (this.hibrid == true && this.endollable == true && this.autonomiaMinimaKm >= 40) {
                this.etiquetaAmbiental = "Z";
            }
            if (this.categoriaElectric.equals("BEV") || this.categoriaElectric.equals("REEV") || this.categoriaElectric.equals("PHEV")) {
                this.etiquetaAmbiental = "Z";
            }
            if (this.combustible.equals("pila")) {
                this.etiquetaAmbiental = "Z";
            }
        }

        if (this.tipusVehicle == TipusV.moto) {
            if (this.nivellEmisionsEuro == 2) {
                this.etiquetaAmbiental = "B";
            }
            if (this.nivellEmisionsEuro == 4 || this.nivellEmisionsEuro == 3) {
                this.etiquetaAmbiental = "C";
            }
            if (categoriaElectric.equals("HEV") || categoriaElectric.equals("PHEV")) {
                this.etiquetaAmbiental = "ECO";
            }
            if ((categoriaElectric.equals("HEV") || categoriaElectric.equals("PHEV")) && autonomiaMinimaKm >= 40) {
                this.etiquetaAmbiental = "Z";
            }
        }
    }

    public void showstats() {
        menu.menu.show("------------------------");
        menu.menu.show("Modelo:");
        menu.menu.show(this.model);
        menu.menu.show("Marca:");
        menu.menu.show(this.marca);
        menu.menu.show("Precio X Dia:");
        menu.menu.show(String.valueOf(this.preuBase));
        menu.menu.show("Etiqueta Ambiental:");
        menu.menu.show(this.etiquetaAmbiental);
        menu.menu.show("Tipo de motor");
        menu.menu.show(motor.getTipus());
        menu.menu.show("Tipo de potencia");
        menu.menu.showint(motor.getPotencia());

        menu.menu.show("Ruedas");
        for (int i = 0; i < rodes.size(); i++) {
            menu.menu.show("Rueda ");
            menu.menu.showint(i + 1);
            menu.menu.show("Diametro");
            menu.menu.showint(rodes.get(i).getDiametre());
            menu.menu.show("Marca");
            menu.menu.show(rodes.get(i).getMarca());
        }

        
        menu.menu.show("------------------------");
    }

    public double calcularPreu(double dies) {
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

    public Roda[] getRodes() {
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

    public double getPreuBase() {
        return preuBase;
    }

    public Motor getMotor() {
        return motor;
    }

    public ArrayList<Roda> getRoda() {
        return rodes;
    }

    public String getEtiquetaAmbiental() {
        return etiquetaAmbiental;
    }
}