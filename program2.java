//with parameter and no return type
import java.io.*;
class student{
public void oddoreven(int num){
if(num%2==0){
System.out.println("even number");
}else{
System.out.println("odd number");
}
}
}
class program2{
public static void main(String[]args){
student s1=new student();
s1.oddoreven(15);
}
}