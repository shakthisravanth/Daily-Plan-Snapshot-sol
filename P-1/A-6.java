import java.util.Scanner;

public class DailyPlan {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        System.out.println("Enter your daily study hours:");
        double hours = sc.nextDouble();

        System.out.println("Enter your gender (M/F):");
        char gender = sc.next().charAt(0);

        System.out.println("Is today a holiday? (true/false):");
        boolean isHoliday = sc.nextBoolean();

        System.out.println("----- Student Profile -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Daily Study Hours: " + hours);
        System.out.println("Gender: " + gender);
        System.out.println("Is Today Holiday: " + isHoliday);
    }
}