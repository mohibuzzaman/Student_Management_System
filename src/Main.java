import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter Name: ");
                String name = scanner.nextLine();
                System.out.print("Enter Email: ");
                String email = scanner.nextLine();
                System.out.print("Enter Course: ");
                String course = scanner.nextLine();
                manager.addStudent(name, email, course);

            } else if (choice == 2) {
                List<Student> list = manager.getAllStudents();
                System.out.println("\n--- Student List ---");
                for (Student s : list) {
                    System.out.println("ID: " + s.getId() + " | Name: " + s.getName() + " | Email: " + s.getEmail() + " | Course: " + s.getCourse());
                }

            } else if (choice == 3) {
                System.out.print("Enter Student ID to delete: ");
                int id = scanner.nextInt();
                manager.deleteStudent(id);

            } else if (choice == 4) {
                System.out.println("Exiting Application. Thank you!");
                break;
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        }
        scanner.close();
    }
}