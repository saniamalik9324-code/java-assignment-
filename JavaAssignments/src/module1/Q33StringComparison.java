import java.util.Scanner;

public class Q33StringComparison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = sc.nextLine();

        System.out.print("Enter second string: ");
        String second = sc.nextLine();

        System.out.println("\nUsing == : " + (first == second));
        System.out.println("Using equals(): " + first.equals(second));

        sc.close();
    }
}