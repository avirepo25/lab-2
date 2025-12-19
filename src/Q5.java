import java.util.Scanner;

class Student {
    int roll;
    String name;
    double cgpa;

    // Method to read student details
    public void read(Scanner sc) {
        System.out.print("Enter Roll No: ");
        roll = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();
    }

    // Method to display student details
    public void display() {
        System.out.println("Roll No: " + roll + ", Name: " + name + ", CGPA: " + cgpa);
    }
}

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];
        int minIndex = 0;

        // Read student details
        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            System.out.println("\nEnter details for Student " + (i + 1));
            students[i].read(sc);

            // Track lowest CGPA
            if (students[i].cgpa < students[minIndex].cgpa) {
                minIndex = i;
            }
        }

        // Display all students
        System.out.println("\nStudent Details:");
        for (Student s : students) {
            s.display();
        }

        // Display student with lowest CGPA
        System.out.println("\nStudent with lowest CGPA:");
        students[minIndex].display();

        sc.close();
    }
}