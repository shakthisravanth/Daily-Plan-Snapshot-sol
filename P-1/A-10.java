import java.util.Scanner;

public class DailyPlan {

    static String getProfile(String name, int age, double hours, char gender, boolean isHoliday) {

        return "----- Student Profile -----\n"
                + "Name: " + name + "\n"
                + "Age: " + age + "\n"
                + "Daily Study Hours: " + hours + "\n"
                + "Gender: " + gender + "\n"
                + "Is Today Holiday: " + isHoliday;
    }

    static void printSnapshot(String task1, String task2, String task3) {

        System.out.println();
        System.out.println("Today's Tasks:");
        System.out.println("1. " + task1);
        System.out.println("2. " + task2);
        System.out.println("3. " + task3);
    }

    static void runDailyPlanner() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        System.out.println("Enter daily study hours:");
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

        String profile = getProfile(name, age, hours, gender, isHoliday);
        System.out.println();
        System.out.println(profile);

        printSnapshot(task1, task2, task3);
    }

    public static void main(String[] args) {
        runDailyPlanner();
    }
}
