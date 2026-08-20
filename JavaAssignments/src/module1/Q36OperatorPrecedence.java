import java.util.Scanner;

public class Q36OperatorPrecedence {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        int result = a + b * c;

        System.out.println("Result of a + b * c = " + result);

        sc.close();
    }
}