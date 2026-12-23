public class operators {
    public static void main(String[] args) {

        int a = 17;  
        int b = 5;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Remainder: " + (a % b));

        // Relational Operators
        System.out.println(a > b);
        System.out.println(a == b);

        // Logical Operators
        System.out.println(a > 10 && b < 10);
        System.out.println(a < 10 || b == 5);

        // Assignment Operators
        int x = 10;
        x += 5;
        System.out.println("Assignment: " + x);

        // Unary Operators
        int y = 5;
        y++;
        System.out.println("Increment: " + y);
        y--;
        System.out.println("Decrement: " + y);

        // Pre and Post Increment
        int z = 8;
        System.out.println(z++);
        System.out.println(++z);
    }
}
