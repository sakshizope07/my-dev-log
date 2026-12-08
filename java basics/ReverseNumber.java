public class ReverseNumber {
    public static void main(String[] args) {

        int n = 1234;
        int reverse = 0;
        int lastDigit;

        while (n > 0) {

            lastDigit = n % 10;

            reverse = reverse * 10 + lastDigit;

            n = n / 10;
        }

        System.out.println("Reversed number: " + reverse);
    }
}