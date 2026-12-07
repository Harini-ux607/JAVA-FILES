//no parameter -with return type

import java.io.*;
class student{
public String oddoreven(){
int num=20;
if(num%2==0){
return("even number");
}
else{
return("odd number");
}
}
}
class program3{
public static void main(String[]args){
student s1=new student();
String result=s1.oddoreven();
System.out.println(result);
}
}