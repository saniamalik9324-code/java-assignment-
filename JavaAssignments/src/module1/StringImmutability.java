import java.util.Scanner;

public class StringImmutability {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.println("Original String: " + text);

        text.concat(" Java");

        System.out.println("After concat(): " + text);

        text = text.concat(" Java");

        System.out.println("After assigning: " + text);

        sc.close();
    }
}