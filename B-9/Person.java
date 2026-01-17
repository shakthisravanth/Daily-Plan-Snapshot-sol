public class Person {
    protected int id;
    protected String name;
    protected int age;

    public Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() { 
        return id; 
    }
    public String getName() { 
        return name; 
    }
    public int getAge() {
        return age; 
    }
    // setters added for update support
    public void setName(String name) {
        if(name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if(age > 0) {
            this.age = age;
        }
    }
}
