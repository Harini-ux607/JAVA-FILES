import java.io.*;
import java.util.*;
class level{
public int a,b,c;
public void initialize(){
a=100;
b=50;
}
public void addition(){
c=a+b;
System.out.println("addition :"+c);
}
}
class level1 extends level{
public void subtraction(){
c=a-b;
System.out.println("Subtraction:"+c);
}
}
class level2 extends level1{
public void multiplication(){
c=a*b;
System.out.println("multiplication:"+c);
}
}
class multi{
public static void main(String[]args){
level2 l=new level2();
l.initialize();
l.addition();
l.subtraction();
l.multiplication();
}
}
