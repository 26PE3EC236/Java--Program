import java.io.*;
public class FactorialDoWhile
{
public static void main(String args[ ])throws IOException
{
int n,i,f=1;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
do
{
f=f*i;
i++;
}while(i<=n);
System.out.println("Factorial = " + f);
}
}