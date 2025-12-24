import java.util.Scanner;

class Publication {
    protected String title;
    protected double price;

    public void getdata() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter title: ");
        title = sc.nextLine();
        System.out.print("Enter price: ");
        price = sc.nextDouble();
    }

    public void putdata() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
    }
}

class Book extends Publication {
    private int pageCount;

    @Override
    public void getdata() {
        super.getdata();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter page count: ");
        pageCount = sc.nextInt();
    }

    @Override
    public void putdata() {
        super.putdata();
        System.out.println("Page Count: " + pageCount);
    }
}

class Tape extends Publication {
    private double playingTime;

    @Override
    public void getdata() {
        super.getdata();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter playing time (minutes): ");
        playingTime = sc.nextDouble();
    }

    @Override
    public void putdata() {
        super.putdata();
        System.out.println("Playing Time (minutes): " + playingTime);
    }
}

public class PublishingTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book book1 = new Book();
        System.out.println("Enter Book Details:");
        book1.getdata();

        Tape tape1 = new Tape();
        System.out.println("\nEnter Tape Details:");
        tape1.getdata();

        System.out.println("\nBook Details:");
        book1.putdata();

        System.out.println("\nTape Details:");
        tape1.putdata();
    }
}
