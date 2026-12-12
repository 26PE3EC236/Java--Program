import java.io.*;
public class PrimeDoWhile
{
public static void main(String args[ ])throws IOException
{
int n,i,count=0;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
do
{
if(n%i==0)
{
count++;
}
i++;
}while(i<=n);
if(count==2)
System.out.println("Prime number");
else
System.out.println("Not a prime number");
}
}