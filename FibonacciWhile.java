import java.io.*;
public class FibonacciWhile
{
public static void main(String args[ ])throws IOException
{
int n,i,a=0,b=1,c;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter terms:");
n=Integer.parseInt(br.readLine( ));
i=1;
while(i<=n)
{
System.out.println(a);
c=a+b;
a=b;
b=c;
i++;
}
}
}
