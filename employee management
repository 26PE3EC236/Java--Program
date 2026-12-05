import java.io.*;

class Emp
{
    int empId;
    String empName;
    String role;
    int salary;

    void showEmp()
    {
        System.out.println("Employee ID   : " + empId);
        System.out.println("Employee Name : " + empName);
        System.out.println("Role          : " + role);
        System.out.println("Salary        : " + salary);
    }
}

class Dept extends Emp
{
    String department;

    void getDetails(BufferedReader br) throws IOException
    {
        System.out.print("Enter Employee Name: ");
        empName = br.readLine();

        System.out.print("Enter Department: ");
        department = br.readLine();

        empId = 101;
        role = "Software Engineer";
        salary = 15000;
    }

    void showDetails()
    {
        System.out.println("\n--- Employee Details ---");

        showEmp();

        System.out.println("Department   : " + department);
    }
}

public class SingleInheritance
{
    public static void main(String args[]) throws IOException
    {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        Dept d = new Dept();

        d.getDetails(br);
        d.showDetails();
    }
}
