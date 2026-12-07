//with parameter -with return type

import java.io.*;
class student{
public String oddoreven(int num){
if(num%2==0){
return("even number");
}
else{
return("odd number");
}
}
}
class program4{
public static void main(String[]args){
student s1=new student();
String result=s1.oddoreven(15);
System.out.println(result);
}
}