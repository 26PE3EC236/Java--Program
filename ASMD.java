import java.io.*;

class ASMD {
    int a, b;

    
    void sum(int x, int y) {
        a = x;
        b = y;
        int r = x + y;
        System.out.println("Addition=" + r);
    }

    void sub(int x, int y) {
        a = x;
        b = y;
        int r = x - y;
        System.out.println("Subtraction=" + r);
    }

    void mul(int x, int y) {
        a = x;
        b = y;
        int r = x * y;
        System.out.println("Multiplication=" + r);
    }

    void div(int x, int y) {
        a = x;
        b = y;
        if (y == 0) {
            System.out.println("Division= Error: Division by zero");
        } else {
            int r = x / y;
            System.out.println("Division=" + r);
        }
    }

    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        ASMD t1 = new ASMD();

        System.out.println("Enter a value");
        a = Integer.parseInt(br.readLine());

        System.out.println("Enter b value");
        b = Integer.parseInt(br.readLine());

        System.out.println("Enter choice (1: Add, 2: Subtract, 3: Multiply, 4: Divide)");
        int choice = Integer.parseInt(br.readLine());

        switch (choice) {
            case 1:
                t1.sum(a, b);
                break;
            case 2:
                t1.sub(a, b);
                break;
            case 3:
                t1.mul(a,b);
                break;
            case 4:
                t1.div(a,b);
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
    }
}
