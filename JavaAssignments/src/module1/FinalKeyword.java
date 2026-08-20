class Parent {
    final void display() {
        System.out.println("This is a final method");
    }
}

final class FinalClass {
    void show() {
        System.out.println("This is a final class");
    }
}

public class FinalKeyword {
    public static void main(String[] args) {

        final int number = 100;

        System.out.println("Final variable: " + number);

        Parent parent = new Parent();
        parent.display();

        FinalClass object = new FinalClass();
        object.show();
    }
}