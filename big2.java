import java.io.*;
class big2
{
 
public static void main(String args[ ])throws IOException
{
int a,b;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.println("enter 'A' number");
a=Integer.parseInt(br.readLine( ));
System.out.println("enter 'B' number");
b=Integer.parseInt(br.readLine( ));
if(a==b)
{
  System.out.println("Both  are  equal");
}
else
if(a>b)
{
System.out.println("A is big="+a);
}

else
System.out.println("B is big="+b);
}

}