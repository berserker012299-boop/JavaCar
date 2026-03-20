
package org.JavaCar;
import java.util.Scanner;
public class MenuController implements Menu{
    Scanner ns = new Scanner(System.in);
@Override
public void show(String s){
System.out.println(s);
}
public void showil(String s){//igual que anteror pero lo muestra en la misma linea
System.out.print(s);
}
public void showint(int x){
System.out.println(x);
}
public void showd(double x){
System.out.println(x);
}
@Override
public int getInteger(){
try {
    return ns.nextInt();
}
catch(Exception e) {
  System.out.println("Error, Porfavor introduce un valor numerico");
  return 0;
}
}
@Override
public boolean getBoolean(){
return ns.nextBoolean();
}
@Override
public String getString(){
String a = ns.next();
return a;
}
@Override
public double getDouble(){
try {
    return ns.nextDouble();
}
catch(Exception e) {
  System.out.println("Error, Porfavor introduce un valor numerico");
  return 0;
}
}
public int getTipus(TipusV t){

    if (t == TipusV.cotxe) {
        return 1;
    }
    if (t == TipusV.moto) {
        return 2;
    }
    if (t == TipusV.furgoneta) {
        return 3;
    }
    else {
        System.out.println("Porfavor introduce un valor valido");
        return 0;
    }
}
public String getTipusS(TipusV t){

    if (t == TipusV.cotxe) {
        return "Turismo";
    }
    if (t == TipusV.moto) {
        return "Moto";
    }
    if (t == TipusV.furgoneta) {
        return "Furgoneta";
    }
    else {
        return "Desconocido";
    }
}
public void showTypes(){
    System.out.println("Tipos actualmente disponibles");
    System.out.println("1. Turismo");
    System.out.println("2. Moto");
    System.out.println("3. Furgoneta"); 
}



}