import java.io.*;

class Calculation3
{
    void sum(int a, int b)
    {
        System.out.println("Calculation3 Sum = " + (a + b));
    }

    public static void main(String args[]) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a: ");
        int a = Integer.parseInt(br.readLine());

        System.out.print("Enter b: ");
        int b = Integer.parseInt(br.readLine());

        Calculation3 obj = new MyCalculation();

        obj.sum(a, b);
    }
}

class MyCalculation extends Calculation3
{
   
    void sum(int a, int b)
    {
        System.out.println("MyCalculation Sum = " + (a + b));
    }
}