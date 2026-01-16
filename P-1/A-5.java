import java.util.Scanner;
public class DailyPlan{
    public static void main(String[] args){
        System.out.println("Welcome to Daily Study Planner");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
