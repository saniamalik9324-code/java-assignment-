import java.util.Scanner;

class Calculator {

    static void staticMethod() {
        System.out.println("This is a static method.");
    }

    void nonStaticMethod() {
        System.out.println("This is a non-static method.");
    }
}

public class Q40StaticNonStatic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        Calculator.staticMethod();

        Calculator calculator = new Calculator();
        calculator.nonStaticMethod();

        System.out.println("Number entered: " + number);

        sc.close();
    }
}
