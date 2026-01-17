package Operators.Arithemetic;

public class UnaryOperator {
    public static void main(String[] args) {

        // (-) Minus operator
        int x = 5;
        int y = -x;
        int z = -y;

        System.out.println("x = " + x + "\ny = " + y + "\nz = " + z);

        // (++a) Pre-Increment
        int a = 10;
        System.out.println(a);
        ++a;
        System.out.println(a);
        a++;
        System.out.println(a);

        int b = 10;
        System.out.println(b++);
        System.out.println(++b);
        System.out.println(b);
    }
}
