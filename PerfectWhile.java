import java.io.*;
public class PerfectWhile
{
public static void main(String args[ ])throws IOException
{
int n,i,sum=0;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
while(i<n)
{
if(n%i==0)
{
sum=sum+i;
}
i++;
}
if(sum==n)
System.out.println("Perfect number");
else
System.out.println("Not a perfect number");
}
}