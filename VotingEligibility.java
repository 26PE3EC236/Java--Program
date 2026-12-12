import java.io.*; 

class VotingEligibility {
    public static void main(String[] args) throws IOException { 

        int age;  
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       
        System.out.print("Enter your age: ");
        age = Integer.parseInt(br.readLine());  
        
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
           
            int yearsLeft = 18 - age; 
            System.out.println("You are not eligible to vote. Please wait " + yearsLeft + " more year(s).");
        }
    }
}