import java.util.Scanner;

class NumberAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        if (num > 0) {
            System.out.println("Positive number");
        }
        else if (num < 0) {
            System.out.println("Negative number");
        }
        else {
            System.out.println("Number is zero");
        }

        for (int i = 1; i <= num; i++) {
            System.out.println(i);
        }

        sc.close();
    }
}