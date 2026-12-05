
class Person {

    String name;
    int age;

    // Default constructor
    Person() {
        name = "Srushti";
        age = 22;
    }

    // Parameterized constructor
    Person(String n, int a) {
        name = n;
        age = a;
    }
}

class Student extends Person {

    // Default constructor
    Student() {
        super();
    }

    // Constructor with 2 parameters
    Student(String n, int a) {
        super(n, a);
    }

    // Constructor with 1 parameter
    Student(String n) {
        super(n, 20);
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("----------------");
    }
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student("Rahul", 23);
        Student s3 = new Student("Priya");

        s1.display();
        s2.display();
        s3.display();
    }
}
