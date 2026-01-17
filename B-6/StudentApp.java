import java.util.ArrayList;

public class StudentApp {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        Student s1 = new Student(101, "Rahul", 21, "Java");
        Student s2 = new Student(102, "Anita", 22, "Python");
        Student s3 = new Student(103, "Kiran", 20, "C++");

        students.add(s1);
        students.add(s2);
        students.add(s3);

        System.out.println("Student List:");

        for (Student s : students) {
            System.out.println(s);
        }
    }
}
