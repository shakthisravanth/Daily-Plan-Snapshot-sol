public class StudentApp {

    public static void main(String[] args) {

        Student s = new Student(101, "Rahul", 21, "Java Full Stack");

        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("Id     : " + s.id);
        System.out.println("Name   : " + s.name);
        System.out.println("Age    : " + s.age);
        System.out.println("Course : " + s.course);
    }
    
}
