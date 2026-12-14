
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Add a new student
    public static void addStudent() {

        System.out.println("\n--- ADD STUDENT ---");

        int id = readInt("Enter Student ID: ");

        if (id <= 0) {
            System.out.println("Student ID must be positive.");
            return;
        }

        if (findStudentById(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        String name = readNonEmptyString("Enter Student Name: ");

        double marks = readDouble("Enter Student Marks: ");

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        Student student = new Student(id, name, marks);

        students.add(student);

        System.out.println("Student added successfully!");
    }

    // View all students
    public static void viewStudents() {

        System.out.println("\n--- ALL STUDENTS ---");

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.displayDetails();
        }
    }

    // Search student by ID
    public static void searchStudent() {

        System.out.println("\n--- SEARCH STUDENT ---");

        int id = readInt("Enter Student ID to search: ");

        Student student = findStudentById(id);

        if (student != null) {
            System.out.println("Student found!");
            student.displayDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update student details
    public static void updateStudent() {

        System.out.println("\n--- UPDATE STUDENT ---");

        int id = readInt("Enter Student ID to update: ");

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Current student details:");
        student.displayDetails();

        String newName = readNonEmptyString("Enter New Name: ");

        double newMarks = readDouble("Enter New Marks: ");

        if (newMarks < 0 || newMarks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        student.setName(newName);
        student.setMarks(newMarks);

        System.out.println("Student details updated successfully!");
    }

    // Delete student by ID
    public static void deleteStudent() {

        System.out.println("\n--- DELETE STUDENT ---");

        int id = readInt("Enter Student ID to delete: ");

        Student student = findStudentById(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        students.remove(student);

        System.out.println("Student deleted successfully!");
    }

    // Find student using ID
    public static Student findStudentById(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Read integer input safely
    public static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // Read decimal number safely
    public static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Read non-empty text
    public static String readNonEmptyString(String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Name cannot be empty.");
        }
    }
}
