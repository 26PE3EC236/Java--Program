import java.io.*;
public class FactorialFor
{
public static void main(String args[ ])throws IOException
{
int n,i,f=1;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
for(i=1;i<=n;i++)
{
f=f*i;
}
System.out.println("Factorial = " + f);
}
}