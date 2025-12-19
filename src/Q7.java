// Rectangle class with constructor overloading
class Rect {
    private double length;
    private double breadth;

    // Default constructor: sets length and breadth to 0
    public Rect() {
        length = 0;
        breadth = 0;
    }

    // Parameterized constructor: sets length and breadth to user values
    public Rect(double l, double b) {
        length = l;
        breadth = b;
    }

    // Method to calculate area
    public double area() {
        return length * breadth;
    }

    // Method to display dimensions and area
    public void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area());
    }
}

// Driver class
public class Q7 {
    public static void main(String[] args) {
        // Using default constructor
        Rect r1 = new Rect();
        System.out.println("Using default constructor:");
        r1.display();

        // Using parameterized constructor
        Rect r2 = new Rect(5.5, 3.2);
        System.out.println("\nUsing parameterized constructor:");
        r2.display();
    }
}