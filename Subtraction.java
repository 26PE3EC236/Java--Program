class Subtraction {
    int a = 50;
    int b = 20;

    void diff(int x, int y) {
        int result = a - b;
        System.out.println("subtraction=" + result);
    }

    public static void main(String args[]) {
        Subtraction obj = new Subtraction();
        obj.diff(10, 20); 
    }
}