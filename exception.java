import java.io.*;
import java.util.*;
class UserException extends Exception{
public UserException(String msg)
{
     super(msg);
}
}
class exception
{
public static void main(String[ ]args)
{
System.out.println("enter a random number");
Scanner s=new Scanner(System.in);
int n=s.nextInt( );
try{
if(n == 10){
System.out.println("number are matched");
}
else{
UserException obj=new UserException("error");
throw obj;
}
}
catch(UserException e){
System.out.println(e.getMessage( ) );
}
}
}