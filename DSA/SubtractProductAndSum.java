package DSA;

import java.util.Scanner;

class SubtractProductAndSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int product = 1;
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;

            product = product * digit;
            sum = sum + digit;

            n = n / 10;
        }

        int result = product - sum;

        System.out.println(result);

        sc.close();
    }
}