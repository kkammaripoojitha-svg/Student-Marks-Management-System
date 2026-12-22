import java.util.Scanner;

class Student {

    String name;
    int rollNumber;
    int[] marks = new int[5];

    // Constructor
    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Calculate total marks
    int calculateTotal() {
        int total = 0;

        for (int mark : marks) {
            total += mark;
        }

        return total;
    }

    // Calculate percentage
    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    // Calculate grade
    String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 75) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 40) {
            return "D";
        } else {
            return "F";
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        // Read student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter name: ");
            String name = sc.next();

            System.out.print("Enter roll number: ");
            int rollNumber = sc.nextInt();

            int[] marks = new int[5];

            // Read and validate marks
            for (int j = 0; j < 5; j++) {

                while (true) {
                    System.out.print("Enter subject " + (j + 1) + " marks: ");
                    int mark = sc.nextInt();

                    if (mark >= 0 && mark <= 100) {
                        marks[j] = mark;
                        break;
                    } else {
                        System.out.println("Invalid marks! Enter between 0 and 100.");
                    }
                }
            }

            students[i] = new Student(name, rollNumber, marks);
        }

        // Print report table
        System.out.println("\n--------------- STUDENT REPORT ---------------");

        System.out.printf("%-15s %-10s %-10s %-12s %-8s%n",
                "Name", "Roll No", "Total", "Percentage", "Grade");

        Student topper = students[0];

        for (Student student : students) {

            System.out.printf("%-15s %-10d %-10d %-12.2f %-8s%n",
                    student.name,
                    student.rollNumber,
                    student.calculateTotal(),
                    student.calculatePercentage(),
                    student.calculateGrade());

            if (student.calculateTotal() > topper.calculateTotal()) {
                topper = student;
            }
        }

        // Display class topper
        System.out.println("\nClass Topper: " + topper.name);
        System.out.println("Roll Number: " + topper.rollNumber);
        System.out.println("Total Marks: " + topper.calculateTotal());

        // Search student by roll number
        System.out.print("\nEnter roll number to search: ");
        int searchRoll = sc.nextInt();

        boolean found = false;

        for (Student student : students) {

            if (student.rollNumber == searchRoll) {

                System.out.println("\nStudent Found!");
                System.out.println("Name: " + student.name);
                System.out.println("Roll Number: " + student.rollNumber);
                System.out.println("Total: " + student.calculateTotal());
                System.out.println("Percentage: " + student.calculatePercentage());
                System.out.println("Grade: " + student.calculateGrade());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }

        sc.close();
    }
}