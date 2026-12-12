import java.io.*;
public class SumEvenWhile
{
public static void main(String args[ ])throws IOException
{
int n,i,sum=0;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
while(i<=n)
{
if(i%2==0)
{
sum=sum+i;
}
i++;
}
System.out.println("Sum = " + sum);
}
}