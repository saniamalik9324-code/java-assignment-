import java.util.Scanner;

public class PrimeUsingWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int divisor = 2;
        boolean isPrime = true;

        if (number <= 1) {
            isPrime = false;
        }

        while (divisor <= number / 2) {

            if (number % divisor == 0) {
                isPrime = false;
                break;
            }

            divisor++;
        }

        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        sc.close();
    }
}