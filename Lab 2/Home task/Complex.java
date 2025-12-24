import java.util.Scanner;

class Simple {
    protected double num1;
    protected double num2;

    Simple() {
    }

    Simple(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public void add() {
        System.out.println("Addition: " + (num1 + num2));
    }

    public void sub() {
        System.out.println("Subtraction: " + (num1 - num2));
    }

    public void mul() {
        System.out.println("Multiplication: " + (num1 * num2));
    }

    public void div() {
        if(num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Error: Division by zero");
        }
    }
}

class Complex extends Simple {

    Complex(double num1, double num2) {
        super(num1, num2);
    }

    @Override
    public void add() {
        if (num1 > 0 && num2 > 0) {
            super.add();
        } else {
            System.out.println("Error: Numbers must be greater than 0 for addition");
        }
    }

    @Override
    public void sub() {
        if (num1 > 0 && num2 > 0) {
            super.sub();
        } else {
            System.out.println("Error: Numbers must be greater than 0 for subtraction");
        }
    }

    @Override
    public void mul() {
        if (num1 > 0 && num2 > 0) {
            super.mul();
        } else {
            System.out.println("Error: Numbers must be greater than 0 for multiplication");
        }
    }

    @Override
    public void div() {
        if (num1 > 0 && num2 > 0) {
            super.div();
        } else {
            System.out.println("Error: Numbers must be greater than 0 for division");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double n1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double n2 = sc.nextDouble();

        Complex c = new Complex(n1, n2);

        System.out.println("\nResults:");
        c.add();
        c.sub();
        c.mul();
        c.div();
    }
}
