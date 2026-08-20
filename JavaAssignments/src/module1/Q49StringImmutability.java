import java.util.Scanner;

public class Q49StringImmutability {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        System.out.println("Original string: " + str);

        str.concat(" Java");

        System.out.println("After concat(): " + str);

        str = str.concat(" Java");

        System.out.println("After assigning result: " + str);

        sc.close();
    }
}