package DSA;

import java.util.Scanner;

class PowerOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        while (n > 1 && n % 2 == 0) {
            n = n / 2;
        }

        if (n == 1) {
            System.out.println("True");
        } else {
            System.out.println("False");
        }

        sc.close();
    }
}