public class StudentApp {

    public static void main(String[] args) {

        Student s = new Student();

        s.id = 101;
        s.name = "Rahul";
        s.age = 21;
        s.course = "Java Full Stack";

        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("Id     : " + s.id);
        System.out.println("Name   : " + s.name);
        System.out.println("Age    : " + s.age);
        System.out.println("Course : " + s.course);
    }
    
}
