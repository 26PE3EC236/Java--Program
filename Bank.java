import java.io.*;

class Bank {

    int amount;

    void bob(int x) {
        amount = x;

        if (amount <= 20000)
            System.out.println("BOB -- Possible to withdraw");
        else
            System.out.println("BOB -- Not possible to withdraw");
    }

    void sbi(int x) {
        amount = x;

        if (amount <= 25000)
            System.out.println("SBI -- Possible to withdraw");
        else
            System.out.println("SBI -- Not possible to withdraw");
    }

    void unb(int x) {
        amount = x;

        if (amount <= 5000)
            System.out.println("UNB -- Possible to withdraw");
        else
            System.out.println("UNB -- Not possible to withdraw");
    }

    void hdfc(int x) {
        amount = x;

        if (amount <= 50000)
            System.out.println("HDFC -- Possible to withdraw");
        else
            System.out.println("HDFC -- Not possible to withdraw");
    }

    void iob(int x) {
        amount = x;

        if (amount <= 30000)
            System.out.println("IOB -- Possible to withdraw");
        else
            System.out.println("IOB -- Not possible to withdraw");
    }

    public static void main(String args[]) throws IOException {

        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        Bank t1 = new Bank();

        System.out.println("Enter amount");
        int amount = Integer.parseInt(br.readLine());

        System.out.println("\nBank -- Money Limit");
        System.out.println("1 -- BOB -- 20000");
        System.out.println("2 -- SBI -- 25000");
        System.out.println("3 -- UNB -- 5000");
        System.out.println("4 -- HDFC -- 50000");
        System.out.println("5 -- IOB -- 30000");

        System.out.println("\nEnter choice");
        int choice = Integer.parseInt(br.readLine());

        switch (choice) {

            case 1:
                t1.bob(amount);
                break;

            case 2:
                t1.sbi(amount);
                break;

            case 3:
                t1.unb(amount);
                break;

            case 4:
                t1.hdfc(amount);
                break;

            case 5:
                t1.iob(amount);
                break;

            default:
                System.out.println("Invalid choice!");
                break;
        }
    }
}