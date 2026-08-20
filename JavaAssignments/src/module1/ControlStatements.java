import java.util.Scanner;

public class ControlStatements {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // if-else
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number % 2 == 0) {
            System.out.println("If-else: Number is even");
        } else {
            System.out.println("If-else: Number is odd");
        }

        // switch
        System.out.print("Enter a number from 1 to 3: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Switch: You selected One");
                break;

            case 2:
                System.out.println("Switch: You selected Two");
                break;

            case 3:
                System.out.println("Switch: You selected Three");
                break;

            default:
                System.out.println("Switch: Invalid choice");
        }

        // for loop
        System.out.println("For loop:");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        sc.close();
    }
}