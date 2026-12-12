import java.io.*;
class big3
{
 
public static void main(String args[ ])throws IOException
{
int a,b,c;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.println("enter a number");
a=Integer.parseInt(br.readLine( ));
System.out.println("enter a number");
b=Integer.parseInt(br.readLine( ));
System.out.println("enter a number");
c=Integer.parseInt(br.readLine( ));
System.out.println(" ");
if (a>b)
{
if(a>c)
System.out.println("a is big="+a);
else
System.out.println("c is big="+c);
}
else
{
if(c>b)
System.out.println("c is big="+c);
else
System.out.println("b is big="+b);
}
}
}