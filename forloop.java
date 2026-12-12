import java.io.*;
public class forloop
{

public static void main(String args[ ])throws IOException
{
int n,i;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter  number:");
n=Integer.parseInt(br.readLine( ));
for(i=1;i<=n;i++)
{
 
System.out.println(i);
}
}
}





