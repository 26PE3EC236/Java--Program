import java.io.*; 

class EvenOrOdd {
    public static void main(String[] args) throws IOException { 

        int a;  
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter a number: ");
        a = Integer.parseInt(br.readLine());  
   
        if (a % 2 == 0) {
            System.out.println(a + " is an EVEN number.");
        } else {
            System.out.println(a + " is an ODD number.");
        }
    }
}