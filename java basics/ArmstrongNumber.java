class ArmstrongNumber {
    public static void main(String[] args) {

        int n = 153;
        int original = n;
        int sum = 0;
        int digits = 0;
        int lastDigit;

        int temp = n;

        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        temp = n;

        while (temp > 0) {
            lastDigit = temp % 10;
            sum = sum + (int) Math.pow(lastDigit, digits);
            temp = temp / 10;
        }

        if (sum == original) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}