import java.io.*; 

class SwapNumbers {
    public static void main(String[] args) throws IOException { 

        int a, b;  
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        
        System.out.print("Enter value for A: ");
        a = Integer.parseInt(br.readLine());  
        
        System.out.print("Enter value for B: ");
        b = Integer.parseInt(br.readLine());
        
        System.out.println("\n--- Before Swapping ---");
        System.out.println("A = " + a + ", B = " + b);
        
        a = a + b; // 'a' now holds the total sum of both numbers
        b = a - b; // 'b' becomes the original value of 'a'
        a = a - b; // 'a' becomes the original value of 'b'
        
        System.out.println("\n--- After Swapping ---");
        System.out.println("A = " + a + ", B = " + b);
    }
}