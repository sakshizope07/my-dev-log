import java.util.Scanner;

public class ScannerExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Taking Full Name
        System.out.print("Enter your full name: ");
        String name = sc.nextLine();

        // Taking Age
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Taking Percentage
        System.out.print("Enter your percentage: ");
        double percentage = sc.nextDouble();

        // Displaying Details
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);

        sc.close();
    }
}
