import java.io.*;

class GOVTJOB {

    int age, A, B, C, D;

    void checkEligibility(int age, int A, int B, int C, int D) {

        if (age >= 18 && A + B >= 60 && C + D >= 60) {
            System.out.println("Eligible for govt job");
        } 
        else {
            System.out.println("Not eligible for govt job");
        }
    }

    public static void main(String args[]) throws IOException {

        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));

        GOVTJOB t1 = new GOVTJOB();

        System.out.println("Enter age");
        t1.age = Integer.parseInt(br.readLine());

        System.out.println("Enter degree");
        String degree = br.readLine();

        System.out.println("Enter two sub marks A, B");
        t1.A = Integer.parseInt(br.readLine());
        t1.B = Integer.parseInt(br.readLine());

        System.out.println("Enter two sub marks C, D");
        t1.C = Integer.parseInt(br.readLine());
        t1.D = Integer.parseInt(br.readLine());

        t1.checkEligibility(t1.age, t1.A, t1.B, t1.C, t1.D);
    }
}