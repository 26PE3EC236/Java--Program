import java.io.*;
public class EvenDoWhile
{
public static void main(String args[ ])throws IOException
{
int n,i;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
do
{
if(i%2==0)
{
System.out.println(i);
}
i++;
}while(i<=n);
}
}