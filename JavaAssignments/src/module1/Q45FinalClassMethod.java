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

public class Q45FinalClassMethod {
    public static void main(String[] args) {

        Parent parent = new Parent();
        parent.display();

        FinalClass object = new FinalClass();
        object.show();
    }
}