import java.io.*;
public class FibonacciFor
{
public static void main(String args[ ])throws IOException
{
int n,i,a=0,b=1,c;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter terms:");
n=Integer.parseInt(br.readLine( ));
for(i=1;i<=n;i++)
{
System.out.println(a);
c=a+b;
a=b;
b=c;
}
}
}