import org.JavaCar.Vehicle;

public class GestorLloguers {
public int calcularIngresosTotals(Vehicle[] v, int x){
int ingresos = 0;
for (int i = 0; i < v.length; i++){
int preuv=v[i].getPreuBase();
int ivehicle = x * preuv;
ingresos = ingresos+ ivehicle;
}
return ingresos;
}

}
