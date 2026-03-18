
package org.JavaCar;
import java.util.Scanner;
public class MenuController implements Menu{
    Scanner ns = new Scanner(System.in);
@Override
public void show(String s){
System.out.println(s);
}
public void showint(int x){
System.out.println(x);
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