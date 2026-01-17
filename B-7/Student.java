public class Student extends Person {

    private String course;

    public Student(int id, String name, int age, String course) {
        super(id, name, age); 
        this.course = course;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        if (course != null && !course.isEmpty()) {
            this.course = course;
        }
    }

    @Override
    public String toString() {
        return "Id: " + id +
               ", Name: " + name +
               ", Age: " + age +
               ", Course: " + course;
    }
}
