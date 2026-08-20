interface Father {
    void fatherProperty();
}

interface Mother {
    void motherProperty();
}

class Child implements Father, Mother {

    public void fatherProperty() {
        System.out.println("Child inherits father's property");
    }

    public void motherProperty() {
        System.out.println("Child inherits mother's property");
    }
}

public class MultipleInheritance {
    public static void main(String[] args) {

        Child child = new Child();

        child.fatherProperty();
        child.motherProperty();
    }
}