import java.util.Scanner;

public class StringBuilderDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        StringBuilder text = new StringBuilder(input);

        System.out.println("Original: " + text);

        text.append(" Java");
        System.out.println("After append: " + text);

        text.insert(0, "Hello ");
        System.out.println("After insert: " + text);

        text.reverse();
        System.out.println("After reverse: " + text);

        sc.close();
    }
}