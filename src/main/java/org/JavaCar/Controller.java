package org.JavaCar;
import java.util.ArrayList;
public class Controller {
    MenuController menu = new MenuController();
    public void run(){
    boolean run = true;
    while (run == true) {
        menu.show("JAVACAR");
        menu.show("1.");
    }
}
}