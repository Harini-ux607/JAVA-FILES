
import java.io.*;
import java.util.*;
class Shopping{
public static void main(String[]args)
{
Scanner s=new Scanner(System.in);
int budget=5000;
int total=0;
while(total<budget){
System.out.println("enter the name of product:");
String name=s.nextLine();
System.out.println("enter the product price:");
int price=s.nextInt();
s.nextLine();
if(total+price<=budget){
total=total+price;
System.out.println(name+" added");
System.out.println("total amount:"+total);
}
else{
System.out.println(name+" removed");
System.out.println("more than budget");
}
System.out.println("total amount:"+total);
}
System.out.println("shopping completed");
s.close();
}
}
