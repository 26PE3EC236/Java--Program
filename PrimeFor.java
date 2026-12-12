import java.io.*;
public class PrimeFor
{
public static void main(String args[ ])throws IOException
{
int n,i,count=0;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
for(i=1;i<=n;i++)
{
if(n%i==0)
{
count++;
}
}
if(count==2)
System.out.println("Prime number");
else
System.out.println("Not a prime number");
}
}