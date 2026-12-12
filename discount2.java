import java.io.*;

public class discount2 {
    public static void main(String args[]) throws IOException {
        int amt, dc = 0, pay;
        
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        
        System.out.print("Enter amount: "); 
        amt = Integer.parseInt(br.readLine());
        
        
        if (amt >= 500 && amt < 1000) {
            dc = amt * 10 / 100;
        } 
        else if (amt >= 1000 && amt <= 5000) { 
            dc = amt * 20 / 100; 
        }
        
        pay = amt - dc;
        
        
        System.out.println("Pay Amount: " + pay);
        System.out.println("Discount Amount: " + dc);
    }
}