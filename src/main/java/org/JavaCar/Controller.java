package org.JavaCar;

import java.util.ArrayList;

public class Controller {
    MenuController menu = new MenuController();
    ArrayList v = new ArrayList<Vehicle>();
    String m;
    int x;

    public void run() {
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
                            menu.show("Introduce la matricula de el vehiculo deseado");
                            String matricula = menu.getString();
                            menu.show("Introduce la marca de el vehiculo deseado");
                            String marca = menu.getString();
                            menu.show("Introduce el modelo de el vehiculo deseado");
                            String model = menu.getString();
                            menu.show("Introduce el precio base de el vehiculo deseado");
                            double preuBase = menu.getDouble();
                            menu.show("Introduce el tipo de motor de el vehiculo deseado");
                            String tipusm = menu.getString();
                            menu.show("Introduce la potencia en caballos del motor de el vehiculo deseado");
                            int potenciam = menu.getInteger();
                            Motor motor = new Motor(tipusm, potenciam);
                            menu.show("Introduce el numero de ruedas de el vehiculo deseado");
                            int numRodes = menu.getInteger();
                            ArrayList<Roda> rodes = new ArrayList<Roda>();
                            for (int i = 0; i < numRodes; i++) {
                                menu.show("Introduce el tipo de rueda " + (i + 1));
                                String tipusRoda = menu.getString();
                                menu.show("Introduce el diametro de la rueda (cm)" + (i + 1));
                                int diametre = menu.getInteger();
                                Roda roda = new Roda(tipusRoda, diametre);
                                rodes.add(roda);
                            }

                            menu.show("Introduce el tipo de combustible de tu vehiculo");
                            menu.show("1. Combustibles fosiles");
                            menu.show("2. Electrico");
                            menu.show("3. Hibrido");
                            int d = menu.getInteger();
                            boolean electric = false;
                            boolean hibrid = false;
                            boolean endollable = false;
                            String combustible = "";
                            int nivellEmisionsEuro = 0;
                            String categoriaElectric = "";
                            switch (d) {
                                case 1:
                                    menu.show("Introduce el tipo de combustible del vehiculo");
                                    combustible = menu.getString();
                                    menu.show("Introduce el nivel de emisiones euro del vehiculo");
                                    nivellEmisionsEuro = menu.getInteger();
                                    break;
                                case 2:
                                    electric = true;
                                    menu.show("Introduce la categoria electrica del vehiculo");
                                    categoriaElectric = menu.getString();
                                    break;
                                case 3:
                                    menu.show("Introduce si el vehiculo es endollable (true/false)");
                                    endollable = menu.getBoolean();
                                    menu.show("Introduce el tipo de combustible del vehiculo");
                                    combustible = menu.getString();
                                    menu.show("Introduce el nivel de emisiones euro del vehiculo");
                                    nivellEmisionsEuro = menu.getInteger();
                                    electric = true;
                                    menu.show("Introduce la categoria electrica del vehiculo");
                                    categoriaElectric = menu.getString();
                                    break;

                                default:
                                    break;
                            }

                            menu.show("Introduce la autonomia minima en km del vehiculo");
                            int autonomiaMinimaKm = menu.getInteger();
                            menu.show("Introduce el numero de placas de el vehiculo deseado");
                            int numeroPlaces = menu.getInteger();
                            menu.show("Es tu vehiculo...");
                            menu.showTypes();
                            x = menu.getInteger();

                            switch (x) {
                                case 1:
                                    Cotxe cotxe = new Cotxe(matricula, marca, model, preuBase, motor, rodes, combustible, nivellEmisionsEuro, hibrid, electric, autonomiaMinimaKm, endollable, categoriaElectric, numeroPlaces);
                                    cotxe.calcularEtiqueta();
                                    v.add(cotxe);
                                    menu.show("Coche añadido a la base de datos");
                                    break;
                                case 2:
                                    Moto moto = new Moto(matricula, marca, model, preuBase, motor, rodes, combustible, nivellEmisionsEuro, hibrid, electric, autonomiaMinimaKm, endollable, categoriaElectric, numeroPlaces);
                                    moto.calcularEtiqueta();
                                    v.add(moto);
                                    menu.show("Moto añadido a la base de datos");
                                    break;
                                case 3:
                                    Furgoneta furgoneta = new Furgoneta(matricula, marca, model, preuBase, motor, rodes, combustible, nivellEmisionsEuro, hibrid, electric, autonomiaMinimaKm, endollable, categoriaElectric, numeroPlaces);
                                    furgoneta.calcularEtiqueta();
                                    v.add(furgoneta);
                                    menu.show("Furgoneta añadido a la base de datos");
                                    break;
                                default:
                                    menu.show("Tipo de vehiculo no disponible, porfavor intentalo de nuevo");
                                    break;
                                    
                            }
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
                            menu.show("5. Numero de plazas");
                            menu.show("6. Mostrar todos");
                            select = menu.getInteger();
                            switch (select) {
                                case 1:
                                    menu.show("Introduce la matricula de el vehiculo deseado");
                                    m = menu.getString();
                                    Vehicle l = GestorLloguers.filtrarPerMatricula(v, m);
                                    break;
                                case 2:
                                    menu.show("Introduce el precio Maximo");
                                    x = menu.getInteger();
                                    GestorLloguers.mostrarPerPreu(v, x);
                                    break;
                                case 3:
                                    menu.show("Introduce la letra de la etiqueta");
                                    m = menu.getString();
                                    GestorLloguers.mostrarPeretiqueta(v, m);
                                    break;
                                case 4:
                                    menu.show("Introduce el tipo de vehiculo");
                                    menu.showTypes();
                                    x = menu.getInteger();
                                    GestorLloguers.mostrarPerTipusV(v, x);
                                    break;
                                case 5:
                                    menu.show("Introduce el numero de plazas");
                                    x = menu.getInteger();
                                    GestorLloguers.mostrarPerPlaces(v, x);
                                    break;
                                case 6:
                                    GestorLloguers.mostrarPerPreu(v, 999999999);
                                    break;
                                default:
                                    menu.show("Opcio invalida");
                                    break;
                            }
                            break;
                        default:
                            menu.show("Opcion invalida");
                            break;
                    }

                    break;
                case 2:
                    menu.show("1. Calcular precio de un vehiculo");
                    menu.show("2. Calcular ingresos totales");
                    select = menu.getInteger();
                    switch (select) {
                        case 1:
                            menu.show("Introduce la matricula de el vehiculo deseado");
                            m = menu.getString();
                            menu.show("Introduce la cantidad de dias que sera alquilado");
                            double d = menu.getDouble();
                            Vehicle l = GestorLloguers.filtrarPerMatricula(v, m);
                            menu.showd(l.calcularPreu(d));
                            break;
                        case 2:
                            menu.show(
                                    "Introduce la cantidad de dias que quieres calcular los beneficios de todos tus coches");
                            double b = menu.getDouble();
                            menu.showd(GestorLloguers.calcularIngressosTotals(v, b));
                            break;

                        default:
                            menu.show("Opcion invalida");
                            break;
                    }
                    break;

                default:
                    menu.show("Opcion invalida");
                    break;
            }

        }
    }
}