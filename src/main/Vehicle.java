import org.JavaCar.Llogable;

public abstract class Vehicle implements Llogable{
    protected String matricula;
    protected String marca;
    protected String modelo;
    protected int preuBase;
    protected Motor motor;
    protected Rodes[] rodes;
    protected String etiquetaAmbiental;

    public Vehicle(String matricula, String marca, String modelo, int preuBase, Motor motor, Rodes[] rodes) {
        this.matricula = matricula;
        this.marca = marca;
        this.modelo = modelo;
        this.preuBase = preuBase;
        this.motor = motor;
        this.rodes = rodes;
    }

    public getMatricula() {
        return matricula;
    }

    public getMarca() {
        return marca;
    }

    public getModelo() {
        return modelo;
    }

    public getPreuBase() {
        return preuBase;
    }

    public getMotor() {
        return motor;
    }

    public getRodes() {
        return rodes;
    }

    public getEtiquetaAmbiental() {
        return etiquetaAmbiental;
    }

    


}
