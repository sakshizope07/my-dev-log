public class TypeConversion {
    public static void main(String[] args) {

        // Widening Casting
        int num1 = 25;
        double num2 = num1;

        System.out.println("Widening Casting:");
        System.out.println("Integer value: " + num1);
        System.out.println("Double value: " + num2);

        // Narrowing Casting
        double price = 45.5;
        int newPrice = (int) price;

        System.out.println("\nNarrowing Casting:");
        System.out.println("Double value: " + price);
        System.out.println("Integer value: " + newPrice);
    }
}
