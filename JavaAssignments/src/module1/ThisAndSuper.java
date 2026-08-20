class Parent {
    String name = "Parent";

    void display() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {
    String name = "Child";

    void display() {
        System.out.println("Child name: " + this.name);
        System.out.println("Parent name: " + super.name);

        super.display();
    }
}

public class ThisAndSuper {
    public static void main(String[] args) {

        Child child = new Child();
        child.display();
    }
}
