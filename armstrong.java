import java.io.*;
import java.util.*;
class armstrong{
    public static void main(String[]args){
        Scanner s=new Scanner(System.in);
        System.out.println("enter a number:");
        int num=s.nextInt();
        int original=num;
        int sum=0;
        while(num>0){
            int digit=num%10;
            sum=sum+(digit*digit*digit);
            num=num/10;
        }
        if(sum==original){
            System.out.println("armstrong number");
        }
        else{
            System.out.println("not a armstrong number");
        }
    }
}