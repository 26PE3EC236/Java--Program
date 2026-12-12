import java.io.*;
public class EvenWhile
{
public static void main(String args[ ])throws IOException
{
int n,i;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
i=1;
while(i<=n)
{
if(i%2==0)
{
System.out.println(i);
}
i++;
}
}
}