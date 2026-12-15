//static data and static method
import java.io.*;
class mobile
{
    public static int count;//static data
    public mobile()
    {
       count=0;
    }
    public void increment()
    {
        count++;
    }
    public static void display()//static method
    {
        System.out.println("Mobile Count is " + count);
    }
}
class data1
{
    public static void main(String[] args)
    {
        mobile m1 = new mobile();
        mobile m2 = new mobile();
        mobile m3 = new mobile();
        m1.increment();
        m2.increment();
        m3.increment();
        mobile.display();
    }
}
