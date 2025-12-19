// Class with overloaded subtract methods
class Calculator {
    // Subtract two integers
    public int subtract(int a, int b) {
        return a - b;
    }

    // Subtract three integers
    public int subtract(int a, int b, int c) {
        return a - b - c;
    }

    // Subtract two doubles
    public double subtract(double a, double b) {
        return a - b;
    }

    // Subtract one double from one int
    public double subtract(int a, double b) {
        return a - b;
    }

    // Subtract one int from one double
    public double subtract(double a, int b) {
        return a - b;
    }
}

// Driver class
public class Q6 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Using different subtract methods
        System.out.println("Subtract(int, int): " + calc.subtract(10, 5));
        System.out.println("Subtract(int, int, int): " + calc.subtract(20, 5, 3));
        System.out.println("Subtract(double, double): " + calc.subtract(15.5, 4.2));
        System.out.println("Subtract(int, double): " + calc.subtract(10, 2.5));
        System.out.println("Subtract(double, int): " + calc.subtract(12.5, 3));
    }
}