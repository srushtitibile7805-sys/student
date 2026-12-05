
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

    // One parameter constructor
    Student(String n) {
        super(n, 20);
    }

    // Two parameter constructor
    Student(String n, int a) {
        super(n, a);
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student("Rahul");
        Student s3 = new Student("Priya", 21);

        s1.display();
        s2.display();
        s3.display();
    }
}
