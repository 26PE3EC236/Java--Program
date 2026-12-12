import java.io.*;
class ExceptionHandling
{
public static void main(String args[])throws IOException
{
BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
int m,n,i,j;
System.out.println("enter row size of matrix");
m=Integer.parseInt(br.readLine());
System.out.println("enter coloumn size of matrix");
n=Integer.parseInt(br.readLine());
int a[][]=new int[n][m];
int b[][]=new int[n][m];
int c[][]=new int[n][m];
System.out.println("enter A elements");
for(i=0;i<n;i++)
{
for(j=0;j<m;j++)
{
a[i][j]=Integer.parseInt(br.readLine());

}

}
System.out.println("enter B elements");
for(i=0;i<n;i++)
{
for(j=0;j<m;j++)
{
b[i][j]=Integer.parseInt(br.readLine());

}

}
for(i=0;i<n;i++)
{
for(j=0;j<m;j++)
{
c[i][j]=a[i][j]+b[i][j];
System.out.print(c[i][j]+" ");
}
System.out.println();
}
}
}