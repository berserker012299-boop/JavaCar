import org.JavaCar.Llogable;

public abstract class Vehicle implements Llogable{
    protected String matricula;
    protected String marca;
    protected String modelo;
    protected int preuBase;
    protected Motor motor;
    protected Rodes[] rodes;
    protected String etiquetaMedioambiental;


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

    public getEtiquetaMedioambiental() {
        return etiquetaMedioambiental;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setPreuBase(int preuBase) {
        this.preuBase = preuBase;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public void setRodes(Rodes[] rodes) {
        this.rodes = rodes;
    }

    public void setEtiquetaMedioambiental(String etiquetaMedioambiental) {
        this.etiquetaMedioambiental = etiquetaMedioambiental;
    }


}
