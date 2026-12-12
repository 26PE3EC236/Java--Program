import java.io.*;
public class fibanacci
{

public static void main(String args[ ])throws IOException
{
int n,i,f1=0,2=1,f3;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("enter  number:");
n=Integer.parseInt(br.readLine( ));
System.out.print(f1);
System.out.print(f2);
for(i=1;i<=n;i++)
	{
	  f3=f1+f2;
	  System.out.println(f3);
	  f1=f2;
	  f2=f3;	
	}
 
}
}
}