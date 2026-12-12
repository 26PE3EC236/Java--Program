import java.io.*;
class perfect
{
public static void main(String args[ ])throws IOException
{
int i,n;
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
System.out.print("the values");
n=Integer.parseInt(br.readLine( ));
int sum=0;
for(i=1;i<n;i++)
{
   if(n%i==0)
    {
      sum=sum+i;
     }
  }

  if(sum==n)
   {
    System.out.println("perfect");
    }
  else
     System.out.println("not a perfct");
}
}
