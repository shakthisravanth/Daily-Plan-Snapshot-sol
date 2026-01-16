public class DailyPlan{
    public static void main(String[] args){
        System.out.println("Welcome to Daily Study Planner");
        String name = "Rahul";
        int age = 21;


        double hours = 2.5;
        boolean isHoliday = false;
        char gender = 'M';


        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Daily Study Hours: " + hours);
        System.out.println("Is Today Holiday: " + isHoliday);
        System.out.println("Gender: " + gender);

        double dailyHours = 2.5;

        double weeklyHours = dailyHours * 7;

        System.out.println("Daily Study Hours: " + dailyHours);
        System.out.println("Weekly Study Hours: " + weeklyHours);
    }
}