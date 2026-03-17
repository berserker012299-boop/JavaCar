
package org.JavaCar;
import java.util.Scanner;
public class Menucontroller implements Menu{
    Scanner ns = new Scanner(System.in);
@Override
public void show(String s){
System.out.println(s);
}
@Override
public int getInteger(){
return ns.nextInt();
}
@Override
public String getString(){
return ns.nextLine();
}
@Override
public double getDouble(){
return ns.nextDouble();
}


}