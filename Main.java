import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

abstract class CC {

    abstract void coursesOffered();

    void place() {
        System.out.println("Places Available:");
        System.out.println("1. Rajahmundry");
        System.out.println("2. Visakhapatnam");
        System.out.println("3. Vijayawada");
        System.out.println("4. Hyderabad");
        System.out.println("5. Kukatpally");
    }
}

class RJY extends CC {

    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    @Override
    void coursesOffered() {

        System.out.println("\nCourses Available:");
        System.out.println("1. Java");
        System.out.println("2. C");
        System.out.println("3. Python");

        try {
            System.out.print("\nEnter course: ");
            String course = br.readLine();

            System.out.print("Enter place number: ");
            int p = Integer.parseInt(br.readLine());

            String place;

            switch (p) {
                case 1:
                    place = "Rajahmundry";
                    break;
                case 2:
                    place = "Visakhapatnam";
                    break;
                case 3:
                    place = "Vijayawada";
                    break;
                case 4:
                    place = "Hyderabad";
                    break;
                case 5:
                    place = "Kukatpally";
                    break;
                default:
                    place = null;
            }

            if (place == null) {
                System.out.println("Invalid Place Number!");
                return;
            }

            int fee;

            if (course.equalsIgnoreCase("Java")) {
                fee = 20000;
            } 
            else if (course.equalsIgnoreCase("C") ||
                     course.equalsIgnoreCase("Python")) {
                fee = 15000;
            } 
            else {
                System.out.println("Invalid Course!");
                return;
            }

            System.out.println("\n----- DETAILS -----");
            System.out.println("Course : " + course);
            System.out.println("Place  : " + place);
            System.out.println("Fee    : " + fee);

        } 
        catch (IOException e) {
            System.out.println("Input Error!");
        } 
        catch (NumberFormatException e) {
            System.out.println("Please enter a valid place number!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        RJY obj = new RJY();

        obj.place();
        obj.coursesOffered();
    }
}