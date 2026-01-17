package String.toString;

public class StringBufferAndBuilder {

    public static void main(String[] args) {

        StringBuilder sb = new StringBuilder("Abhishek");
        sb.append(55);
        sb.append(", This is my name");
        sb.append(75.25);

        sb.toString();

        System.out.println(sb);

    }
}
