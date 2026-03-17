import org.JavaCar.Motor;
import org.JavaCar.Vehicle;

public class Furgoneta extends Vehicle {
    private int capacitatCarga;

    public Furgoneta(String matricula, String marca, String model, int preuBase, Motor motor, Rodes[] rodes, int capacitatCarga) {
        super(matricula, marca, model, preuBase, motor, rodes);
        this.capacitatCarga = capacitatCarga;
    }

    public int getCapacitatCarga() {
        return capacitatCarga;
    }

    public void setCapacitatCarga(int capacitatCarga) {
        this.capacitatCarga = capacitatCarga;
    }

    public int calclarPreu(int dies) {
        return preuBase * dies;
    }
}
