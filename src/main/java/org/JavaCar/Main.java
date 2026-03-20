package org.JavaCar;
public class Main {
    public static void main(String[] args) {
    Vehicle vehicle = new Cotxe("5678DEF", "Ford", "Focus", 28, null, null, 5);
    
    System.out.println(vehicle.getModelo());

    // Controller controller = new Controller();
    // controller.run();
    }
}