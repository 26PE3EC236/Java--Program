import java.io.*;
public class EvenFor
{
public static void main(String args[ ])throws IOException
{
int n,i;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter number:");
n=Integer.parseInt(br.readLine( ));
for(i=1;i<=n;i++)
{
if(i%2==0)
{
System.out.println(i);
}
}
}
}