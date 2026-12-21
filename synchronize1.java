import java.io.*;
class ticket
{
   public synchronized void bookTicket(String name)
{
try{
for(int i=1;i<=5;i++)
{
System.out.println(name +   "is booking ticket...");
Thread.sleep(1000);
}
System.out.println(name+"booked the ticket successfully");
}
catch(InterruptedException ex)
{
System.out.println(ex);
}
}
}
class person1 extends Thread
{
public ticket r;
public void run( )
{
r.bookTicket("person1");
}
}
class person2 extends Thread
{
public ticket r;
public void run( )
{
r.bookTicket("person 2");
}
}
class synchronize1
{
public static void main(String[]args)
{
ticket obj=new ticket( );
person1 p1=new person1( );
person2 p2=new person2( );
p1.r=obj;
p2.r=obj;
p1.start( );
p2.start( );
}
}