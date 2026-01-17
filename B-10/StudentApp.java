import java.util.ArrayList;
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- Student Manager ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    students.add(new Student(id, name, age, course));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.println("\nStudent List:");
                    for (Student st : students) {
                        System.out.println(st);
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int searchId = sc.nextInt();

                    Student found = null;
                    for (Student st : students) {
                        if (st.getId() == searchId) {
                            found = st;
                            break;
                        }
                    }

                    if (found == null) {
                        System.out.println("Student not found!");
                    } else {
                        sc.nextLine();

                        System.out.print("Enter new name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter new age: ");
                        int newAge = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new course: ");
                        String newCourse = sc.nextLine();

                        found.setName(newName);
                        found.setAge(newAge);
                        found.setCourse(newCourse);

                        System.out.println("Student updated successfully!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = sc.nextInt();

                    Student toDelete = null;
                    for (Student st : students) {
                        if (st.getId() == deleteId) {
                            toDelete = st;
                            break;
                        }
                    }

                    if (toDelete == null) {
                        System.out.println("Student not found!");
                    } else {
                        students.remove(toDelete);
                        System.out.println("Student deleted successfully!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
