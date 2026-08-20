class Parent {
    void display() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {

    void display() {
        super.display();
        System.out.println("Child class method");
    }
}

public class Q43OverridingSuper {
    public static void main(String[] args) {

        Child child = new Child();

        child.display();
    }
}