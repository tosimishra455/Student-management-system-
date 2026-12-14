import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNo;
    double marks;

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Calculate Average Marks");
            System.out.println("4. Highest and Lowest Marks");
            System.out.println("5. Summary Report");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks! Enter 0-100.");
                        break;
                    }

                    students.add(new Student(name, roll, marks));

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(
                                "Roll: " + s.rollNo +
                                " | Name: " + s.name +
                                " | Marks: " + s.marks
                            );
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        double total = 0;

                        for (Student s : students) {
                            total += s.marks;
                        }

                        double average = total / students.size();

                        System.out.println("Average Marks: " + average);
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        double highest = students.get(0).marks;
                        double lowest = students.get(0).marks;

                        for (Student s : students) {
                            if (s.marks > highest)
                                highest = s.marks;

                            if (s.marks < lowest)
                                lowest = s.marks;
                        }

                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Lowest Marks: " + lowest);
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No records available.");
                    } else {
                        double total = 0;
                        double highest = students.get(0).marks;
                        double lowest = students.get(0).marks;

                        System.out.println("\n===== SUMMARY REPORT =====");

                        for (Student s : students) {
                            total += s.marks;

                            if (s.marks > highest)
                                highest = s.marks;

                            if (s.marks < lowest)
                                lowest = s.marks;

                            System.out.println(
                                s.rollNo + " | " + s.name +
                                " | " + s.marks
                            );
                        }

                        System.out.println("---------------------------");
                        System.out.println("Total Students: " + students.size());
                        System.out.println("Average Marks: " +
                            total / students.size());
                        System.out.println("Highest Marks: " + highest);
                        System.out.println("Lowest Marks: " + lowest);
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
