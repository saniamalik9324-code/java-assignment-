class Grandparent {
    void grandparentMethod() {
        System.out.println("Grandparent class method");
    }
}

class Parent extends Grandparent {
    void parentMethod() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {
    void childMethod() {
        System.out.println("Child class method");
    }
}

public class Q42MultilevelInheritance {
    public static void main(String[] args) {

        Child child = new Child();

        child.grandparentMethod();
        child.parentMethod();
        child.childMethod();
    }
}