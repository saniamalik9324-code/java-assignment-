class Calculator {

    // Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

class Parent {
    void display() {
        System.out.println("Display method of Parent class");
    }
}

class Child extends Parent {

    // Method Overriding
    void display() {
        System.out.println("Display method of Child class");
    }
}

public class OverloadingOverriding {
    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        System.out.println("Overloading:");
        System.out.println("Sum of two numbers: " + calculator.add(10, 20));
        System.out.println("Sum of three numbers: " + calculator.add(10, 20, 30));

        System.out.println("\nOverriding:");
        Parent object = new Child();
        object.display();
    }
}
