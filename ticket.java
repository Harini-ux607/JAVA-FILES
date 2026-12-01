import java.io.*;
import java.util.*;
class ticket{
public static void main(String[]args){

Scanner s=new Scanner(System.in);
int amount=200;
int discount=0;
System.out.println("enter the age");
int age=s.nextInt();
if(age<5){
amount=0;
}
else if(age>=5 && age<=12){
discount=amount*50/100;
}
else if(age>=13 && age<=17){
discount=amount*25/100;
}
else if(age>=60){
discount=amount*40/100;
}
else{
amount=200;
}
int totalamount=amount-discount;
System.out.println("ticketprice="+totalamount);
}
}

