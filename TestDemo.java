// The class with the main method must come first to use 'java Test.java'
class TestDemo {
    public static void main(String[] args) {
        Test t1 = new Test();
    }
}

class Test {
    int a, b;

    Test() {
        System.out.println("hello friends");
        a = 10;
        b = 20;
        System.out.println("Value of a: " + a);
        System.out.println("Value of b: " + b);
    }
}
