package org.JavaCar;
import java.util.ArrayList;
public class Controller {
    MenuController menu = new MenuController();
    public void run(){
    boolean run = true;
    while (run == true) {
        menu.show("JAVACAR");
        menu.show("1.gestionar vehiculos");
        menu.show("2.gestionar financas");
        menu.show("3.salir");
        int select = menu.getInteger();
        switch (select) {
            case 1:
        
        menu.show("1.añadir vehiculos");
        menu.show("2.eliminar vehiculos");
        menu.show("3.Buscar vehiculos");
        select = menu.getInteger();
        switch (select) {
            case 1:
                GestorLloguers.calcularIngresosTotals();
                break;
            case 2:
                
                break;
            case 3:
                menu.show("Filtrar por");
                menu.show("1. Matricula");
                menu.show("2. Precio");
                menu.show("3. Etiqueta ambiental");
                menu.show("4. Tipo");
                menu.show("5. Marca");
                menu.show("6. Numero de plazas");
                break;
            default:
                break;
        }

                break;
         case 2:
                menu.show("1. Calcular precio de un vehiculo");
                menu.show("2. Calcular ingresos totales");
                break;
        
            default:
            run = false;
                break;
        }

    }
}
}