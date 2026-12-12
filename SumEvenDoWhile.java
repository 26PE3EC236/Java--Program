import java.io.*;
public class SumEvenDoWhile
{
public static void main(String args[ ])throws IOException
{
int n,i,sum=0;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
do
{
if(i%2==0)
{
sum=sum+i;
}
i++;
}while(i<=n);
System.out.println("Sum = " + sum);
}
}