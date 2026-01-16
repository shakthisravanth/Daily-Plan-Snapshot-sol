import java.util.Scanner;

public class DailyPlan {

    static void printSnapshot(String name, int age, double hours,char gender, boolean isHoliday,String task1, String task2, String task3) {

        System.out.println();
        System.out.println("----- Student Profile -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Daily Study Hours: " + hours);
        System.out.println("Gender: " + gender);
        System.out.println("Is Today Holiday: " + isHoliday);

        System.out.println();
        System.out.println("Today's Tasks:");
        System.out.println("1. " + task1);
        System.out.println("2. " + task2);
        System.out.println("3. " + task3);
    }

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

        sc.nextLine();

        System.out.println("Enter Task 1:");
        String task1 = sc.nextLine();

        System.out.println("Enter Task 2:");
        String task2 = sc.nextLine();

        System.out.println("Enter Task 3:");
        String task3 = sc.nextLine();
        
        printSnapshot(name, age, hours, gender, isHoliday, task1, task2, task3);
    }
}
