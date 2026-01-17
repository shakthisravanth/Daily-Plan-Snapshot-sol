import java.util.ArrayList;
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", 21, "Java"));
        students.add(new Student(102, "Anita", 22, "Python"));
        students.add(new Student(103, "Kiran", 20, "C++"));

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- Student Manager ---");
            System.out.println("1. View Students");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nStudent List:");
                    for (Student s : students) {
                        System.out.println(s);
                    }
                    break;

                case 2:
                    System.out.println("Exiting program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
