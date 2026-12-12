import java.io.*;

class Calculation {
    int sum(int a, int b) {
        System.out.println(a + b);
        return a + b;
    }

    int sum(int a, int b, int c) {
        System.out.println(a + b + c);
        return a + b + c;
    }

    int sum(int a, int b, int c, int d) {
        System.out.println(a + b + c + d);
        return a + b + c + d;
    }

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String args[]) throws IOException {
        Calculation obj = new Calculation();

        System.out.println("Enter number of arguments:");
        int n = Integer.parseInt(br.readLine());

        int x, y, z, d;

        switch (n) {
            case 2:
                System.out.println("Enter a: ");
                x = Integer.parseInt(br.readLine());
                System.out.println("Enter b: ");
                y = Integer.parseInt(br.readLine());
                obj.sum(x, y);
                break;

            case 3:
                System.out.println("Enter a: ");
                x = Integer.parseInt(br.readLine());
                System.out.println("Enter b: ");
                y = Integer.parseInt(br.readLine());
                System.out.println("Enter c: ");
                z = Integer.parseInt(br.readLine());
                obj.sum(x, y, z);
                break;

            case 4:
                System.out.println("Enter a: ");
                x = Integer.parseInt(br.readLine());
                System.out.println("Enter b: ");
                y = Integer.parseInt(br.readLine());
                System.out.println("Enter c: ");
                z = Integer.parseInt(br.readLine());
                System.out.println("Enter d: ");
                d = Integer.parseInt(br.readLine());
                obj.sum(x, y, z, d);
                break;

            default:
                System.out.println("Invalid number of arguments");
        }
    }
}
