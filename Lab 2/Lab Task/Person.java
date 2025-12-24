import java.util.Scanner;

class Person {
    protected int id;
    protected String name;
    protected String address;

    Person() {
    }

    Person(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter ID: ");
        id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Address: ");
        address = sc.nextLine();
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
    }
}

class Student extends Person {
    private int rollNumber;
    private double marks;

    Student() {
    }

    Student(int id, String name, String address, int rollNumber, double marks) {
        super(id, name, address);
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public void input() {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll Number: ");
        rollNumber = sc.nextInt();
        System.out.print("Enter Marks: ");
        marks = sc.nextDouble();
    }

    public void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("Enter Student Details:");
        s.input();

        System.out.println("\nStudent Details:");
        s.display();
    }
}
