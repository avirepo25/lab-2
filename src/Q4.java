import java.util.Scanner;

// Rectangle class
class Rectangle {
    private double length;
    private double breadth;
    private double area;
    private double perimeter;

    // Method to read values
    public void read() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length: ");
        length = sc.nextDouble();
        System.out.print("Enter breadth: ");
        breadth = sc.nextDouble();
    }

    // Method to calculate area and perimeter
    public void calculate() {
        area = length * breadth;
        perimeter = 2 * (length + breadth);
    }

    // Method to display results
    public void display() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
    }
}

public class Q4 {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.read();       // read input
        rect.calculate();  // calculate area & perimeter
        rect.display();    // display results
    }
}
