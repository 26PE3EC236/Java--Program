import java.io.*;

class Emp
{
    String name;
    int salary;

    void methodEmp()
    {
        System.out.println("Employee Name : " + name);
        System.out.println("Salary : " + salary);
    }
}

class Dept extends Emp
{
    String department;

    void methodDept()
    {
        System.out.println("Department : " + department);
    }

    public static void main(String args[]) throws Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        Dept obj = new Dept();

        System.out.print("Enter Employee Name : ");
        obj.name = br.readLine();

        System.out.print("Enter Department : ");
        obj.department = br.readLine();

        obj.salary = 15000;

        System.out.println("\nEmployee Details");

        obj.methodEmp();       // calling super class method
        obj.methodDept();      // calling local method

        obj.salary = obj.salary + 1000;

        System.out.println("\nDasara Vacation");
        System.out.println("Hike : 1000");
        System.out.println("New Salary : " + obj.salary);
    }
}