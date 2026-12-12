import java.io.*;
public class FactorialWhile
{
public static void main(String args[ ])throws IOException
{
int n,i,f=1;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
while(i<=n)
{
f=f*i;
i++;
}
System.out.println("Factorial = " + f);
}
}