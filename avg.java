import java.io.*;
public class avg
{

public static void main(String args[ ])throws IOException
{
int m,p,c,sum=0,avg;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.println("enter maths marks");
m=Integer.parseInt(br.readLine( ));
System.out.println("enter physics marks");
p=Integer.parseInt(br.readLine( ));
System.out.println("enter chemistry marks");
c=Integer.parseInt(br.readLine( ));
if(m>=35&&p>=35&&c>=35)
{

sum=m+p+c;
avg=sum/3;
if(avg>=35&&avg<50)

{
System.out.println("third classs");
}
if(avg>=50&&avg<60)
{
System.out.println("second class");
}
else
if(avg>=60)
{
System.out.println("first class");
}
}
else 

System.out.println("fail");
}
}





