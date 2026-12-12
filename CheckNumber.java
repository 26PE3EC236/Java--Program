import java.io.*;

class CheckNumber {
    public static void main(String[] args) throws IOException {

        int num;  
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      
        System.out.print("Enter any number: ");
        num = Integer.parseInt(br.readLine());  
        
        if (num > 0) {
            System.out.println(num + " is a POSITIVE number.");
        } 
        else if (num < 0) {
            System.out.println(num + " is a NEGATIVE number.");
        } 
        else {
            System.out.println("The number is ZERO.");
        }
    }
}
