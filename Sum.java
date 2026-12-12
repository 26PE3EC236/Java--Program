class Sum
{
    int a, b;

    void show()
    {
        System.out.println("Sum class");
    }

    public static void main(String[] args)
    {
        Sum s = new Addition();   // Dynamic Method Dispatch
        s.show();
    }
}

class Addition extends Sum
{
    void show()
    {
        a = 10;
        b = 20;

        int c = a + b;

        System.out.println("Sum: " + c);
    }
}