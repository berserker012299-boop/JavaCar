package org.JavaCar;
import java.util.ArrayList;
public class Controller {
    MenuController menu = new MenuController();
    ArrayList v = new ArrayList<Vehicle>();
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
                
                break;
            case 2:
                 menu.show("Introduce la matricula de el vehiculo deseado");
                        String m = menu.getString();
                        GestorLloguers.borrarPerMatricula(v, m);
                        menu.show("El vehiculo ha sido eliminado");
                break;
            case 3:
                menu.show("Filtrar por");
                menu.show("1. Matricula");
                menu.show("2. Precio");
                menu.show("3. Etiqueta ambiental");
                menu.show("4. Tipo");
                menu.show("5. Marca");
                menu.show("6. Numero de plazas");
                select = menu.getInteger();
                switch (select) {
                    case 1:
                        
                        break;
                    case 2:
                        
                        break;
                    case 3:
                        
                        break;
                    case 4:
                        
                        break;
                    case 5:
                        
                        break;
                    case 6:
                        
                        break;
                
                    default:
                        break;
                }
                break;
            default:
                break;
        }

                break;
         case 2:
                menu.show("1. Calcular precio de un vehiculo");
                menu.show("2. Calcular ingresos totales");
                menu.getInteger();
                select = menu.getInteger();
                switch (select) {
                    case 1:
                        menu.show("Introduce la matricula de el vehiculo deseado");
                        String m = menu.getString();
                        menu.show("Introduce la cantidad de dias que sera alquilado");
                        int d = menu.getInteger();
                        Vehicle l = GestorLloguers.filtrarPerMatricula(v, m);
                        menu.showint(l.calcularPreu(d));
                        break;
                   case 2:
                         menu.show("Introduce la cantidad de dias que quieres alquilar");
                        int b = menu.getInteger();
                        GestorLloguers.calcularIngressosTotals(v, b);
                        break;
                
                    default:
                        break;
                }
                break;
        
            default:
            run = false;
                break;
        }

    }
}
}