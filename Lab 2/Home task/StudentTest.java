import java.util.Scanner;

class Student {
    protected int rollNo;
    protected String name;
    protected String className;

    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.print("Enter Class: ");
        className = sc.nextLine();
    }

    public void putdata() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Class: " + className);
    }
}

class Test extends Student {
    private double T1marks;
    private double T2marks;
    private double T3marks;
    private double Sessional1;
    private double Sessional2;
    private double Assignment;
    private double Final;

    public void getmarks() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter T1 Marks: ");
        T1marks = sc.nextDouble();
        System.out.print("Enter T2 Marks: ");
        T2marks = sc.nextDouble();
        System.out.print("Enter T3 Marks: ");
        T3marks = sc.nextDouble();
        System.out.print("Enter Sessional1 Marks: ");
        Sessional1 = sc.nextDouble();
        System.out.print("Enter Sessional2 Marks: ");
        Sessional2 = sc.nextDouble();
        System.out.print("Enter Assignment Marks: ");
        Assignment = sc.nextDouble();
    }

    public void Finalresult() {
        // Example calculation: sum of all marks / 6
        Final = (T1marks + T2marks + T3marks + Sessional1 + Sessional2 + Assignment) / 6;
    }

    public void putmarks() {
        System.out.println("T1 Marks: " + T1marks);
        System.out.println("T2 Marks: " + T2marks);
        System.out.println("T3 Marks: " + T3marks);
        System.out.println("Sessional1 Marks: " + Sessional1);
        System.out.println("Sessional2 Marks: " + Sessional2);
        System.out.println("Assignment Marks: " + Assignment);
        System.out.println("Final Marks: " + Final);
    }

    public static void main(String[] args) {
        Test student = new Test();
        System.out.println("Enter Student Data:");
        student.getdata();

        System.out.println("\nEnter Marks:");
        student.getmarks();

        student.Finalresult();

        System.out.println("\nStudent Data:");
        student.putdata();

        System.out.println("\nStudent Marks:");
        student.putmarks();
    }
}
