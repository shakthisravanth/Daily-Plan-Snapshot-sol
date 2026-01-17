public class StudentApp {
    public static void main(String[] args) {

        Student s = new Student(101, "Rahul", 21, "Java Full Stack");

        System.out.println("Student Details");
        System.out.println("----------------");
        System.out.println("Id     : " + s.getId());
        System.out.println("Name   : " + s.getName());
        System.out.println("Age    : " + s.getAge());
        System.out.println("Course : " + s.getCourse());

        System.out.println("\nTrying invalid update:");
        s.setAge(-5);

        System.out.println("Age after invalid update: " + s.getAge());
    }
}
