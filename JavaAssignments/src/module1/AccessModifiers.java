package module1;

class Student {
    public String name = "Bhavya";
    private int age = 20;
    protected String course = "Java";

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}

public class AccessModifiers {
    public static void main(String[] args) {

        Student student = new Student();

        student.display();

        System.out.println("Public variable: " + student.name);
        System.out.println("Protected variable: " + student.course);
    }
}