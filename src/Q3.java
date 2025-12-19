
    import java.util.Scanner;

    // Class definition
    class Box {
        private double length;
        private double width;
        private double height;

        // Constructor
        Box(double l, double w, double h) {
            length = l;
            width = w;
            height = h;
        }

        // Method to calculate volume
        public double volume() {
            return length * width * height;
        }
    }
    public class Q3 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Take user input
            System.out.print("Enter length: ");
            double l = sc.nextDouble();

            System.out.print("Enter width: ");
            double w = sc.nextDouble();

            System.out.print("Enter height: ");
            double h = sc.nextDouble();

            // Create Box object
            Box b = new Box(l, w, h);

            // Print volume
            System.out.println("Volume of the box = " + b.volume());

            sc.close();
        }
    }
