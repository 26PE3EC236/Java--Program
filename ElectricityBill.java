import java.io.*;

class ElectricityBill {
    int units;
    int area;
    int type;

    void ruralDomestic(int units) {
        double bill;

        if (units <= 100)
            bill = units * 1;
        else if (units <= 200)
            bill = (100 * 1) + ((units - 100) * 2);
        else
            bill = (100 * 1) + (100 * 2) + ((units - 200) * 3);

        System.out.println("Area = Rural");
        System.out.println("Type = Domestic");
        System.out.println("Total Electricity Bill = Rs." + bill);
    }

    void ruralCommercial(int units) {
        double bill;

        if (units <= 100)
            bill = units * 2;
        else if (units <= 200)
            bill = (100 * 2) + ((units - 100) * 3);
        else
            bill = (100 * 2) + (100 * 3) + ((units - 200) * 4);

        System.out.println("Area = Rural");
        System.out.println("Type = Commercial");
        System.out.println("Total Electricity Bill = Rs." + bill);
    }

    void urbanDomestic(int units) {
        double bill;

        if (units <= 100)
            bill = units * 2;
        else if (units <= 200)
            bill = (100 * 2) + ((units - 100) * 3);
        else
            bill = (100 * 2) + (100 * 3) + ((units - 200) * 5);

        System.out.println("Area = Urban");
        System.out.println("Type = Domestic");
        System.out.println("Total Electricity Bill = Rs." + bill);
    }

    void urbanCommercial(int units) {
        double bill;

        if (units <= 100)
            bill = units * 3;
        else if (units <= 200)
            bill = (100 * 3) + ((units - 100) * 4);
        else
            bill = (100 * 3) + (100 * 4) + ((units - 200) * 6);

        System.out.println("Area = Urban");
        System.out.println("Type = Commercial");
        System.out.println("Total Electricity Bill = Rs." + bill);
    }

    public static void main(String args[]) throws IOException {

        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        ElectricityBill t1 = new ElectricityBill();

        System.out.println("Enter electricity units consumed:");
        t1.units = Integer.parseInt(br.readLine());

        System.out.println("\nSelect Area");
        System.out.println("1. Rural");
        System.out.println("2. Urban");
        System.out.println("Enter choice:");
        t1.area = Integer.parseInt(br.readLine());

        switch (t1.area) {

            case 1:
                System.out.println("\nRural Options");
                System.out.println("1. Domestic");
                System.out.println("2. Commercial");
                System.out.println("Enter choice:");
                t1.type = Integer.parseInt(br.readLine());

                switch (t1.type) {
                    case 1:
                        t1.ruralDomestic(t1.units);
                        break;

                    case 2:
                        t1.ruralCommercial(t1.units);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;

            case 2:
                System.out.println("\nUrban Options");
                System.out.println("1. Domestic");
                System.out.println("2. Commercial");
                System.out.println("Enter choice:");
                t1.type = Integer.parseInt(br.readLine());

                switch (t1.type) {
                    case 1:
                        t1.urbanDomestic(t1.units);
                        break;

                    case 2:
                        t1.urbanCommercial(t1.units);
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
                break;

            default:
                System.out.println("Invalid area choice!");
        }
    }
}