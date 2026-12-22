import java.io.*;
class student
{
private int rollno,mark;
private String name;

public int getRollno( )
{
    return rollno;
}
public String getName( )
{
     return name;
}
public int getMark( )
{
    return mark;
}
public void setRollno(int rollno)
{
   this.rollno=rollno;
}
public void setName(String name)
{
     this.name=name;
}
public void setMark(int mark)
{
    this.mark=mark;
}
}
class getset1{
public static void main(String[ ] args)
{
student s1=new student( );
student s2=new student( );
student s3=new student( );

s1.setRollno(101);
s1.setName("harini");
s1.setMark(90);

s2.setRollno(102);
s2.setName("pavi");
s2.setMark(95);

s3.setRollno(103);
s3.setName("seetha");
s3.setMark(95);

System.out.println(s1.getRollno( ));
System.out.println(s1.getName( ));
System.out.println(s1.getMark( ));

System.out.println(s2.getRollno( ));
System.out.println(s2.getName( ));
System.out.println(s2.getMark( ));

System.out.println(s3.getRollno( ));
System.out.println(s3.getName( ));
System.out.println(s3.getMark( ));


}
}

   