public class SumofDigits {
    public static void main(String[] args) {

        int n = 456;
        int sum = 0;
        int lastDigit;

        while (n > 0) {

            lastDigit = n % 10;

            sum = sum + lastDigit;

            n = n / 10;
        }

        System.out.println("Sum of digits: " + sum);
    }
}