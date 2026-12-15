
public class JavaOperators {
    public static void main(String[] args) {

        int a = 10;
        int b = 5;

        // 1. Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // 2. Unary Operators
        int num = 10;
        System.out.println("Positive: " + num);
        System.out.println("Increment: " + (++num));
        System.out.println("Decrement: " + (--num));

        // 3. Relational Operators
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a < b: " + (a < b));

        // 4. Logical Operators
        System.out.println("AND: " + (a > 5 && b < 10));
        System.out.println("OR: " + (a > 15 || b < 10));
        System.out.println("NOT: " + !(a > b));

        // 5. Assignment Operators
        int x = 10;
        x += 5;
        System.out.println("Add Assignment: " + x);

        x -= 3;
        System.out.println("Subtract Assignment: " + x);

        // 6. Bitwise Operators
        int p = 5;
        int q = 3;

        System.out.println("Bitwise AND: " + (p & q));
        System.out.println("Bitwise OR: " + (p | q));
        System.out.println("Bitwise XOR: " + (p ^ q));
        System.out.println("Bitwise NOT: " + (~p));

        // 7. Shift Operators
        System.out.println("Left Shift: " + (p << 1));
        System.out.println("Right Shift: " + (p >> 1));
    }
}
