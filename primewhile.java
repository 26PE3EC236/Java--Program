import java.io.*;
public class primewhile
{
public static void main(String args[])throws IOException
{
int n,i;
BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine());
i=1;
while(i<=n)
{
if(i%2==0)
{
count++;
}
i++;
}
if(count==2)
{
System.out.println("prime number");
}
else
System.out.println("not a prime number");
}