import java.util.Scanner;

class Student {
    String name;
    int age;

    Student() {
        name = "Unknown";
        age = 0;
    }

    Student(String name) {
        this.name = name;
        age = 0;
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Q37ConstructorOverloading {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter student age: ");
        int age = sc.nextInt();

        Student student1 = new Student();
        Student student2 = new Student(name);
        Student student3 = new Student(name, age);

        System.out.println("\nDefault constructor:");
        student1.display();

        System.out.println("One-parameter constructor:");
        student2.display();

        System.out.println("Two-parameter constructor:");
        student3.display();

        sc.close();
    }
}