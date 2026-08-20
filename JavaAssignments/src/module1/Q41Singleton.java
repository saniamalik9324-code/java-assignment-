class Singleton {

    private static Singleton object;

    private Singleton() {
    }

    public static Singleton getInstance() {

        if (object == null) {
            object = new Singleton();
        }

        return object;
    }

    void display() {
        System.out.println("Singleton object created.");
    }
}

public class Q41Singleton {
    public static void main(String[] args) {

        Singleton object1 = Singleton.getInstance();
        Singleton object2 = Singleton.getInstance();

        object1.display();

        if (object1 == object2) {
            System.out.println("Both references point to the same object.");
        }
    }
}
