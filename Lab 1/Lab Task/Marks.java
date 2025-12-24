import java.util.Scanner;

class Marks {

    int m1, m2, m3;

    void set_marks() {
        Scanner sc = new Scanner(System.in);
        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
    }

    int sum() {
        return m1 + m2 + m3;
    }

    float avg() {
        return (m1 + m2 + m3) / 3.0f;
    }

    public static void main(String[] args) {
        Marks obj = new Marks();
        obj.set_marks();
        System.out.println(obj.sum());
        System.out.println(obj.avg());
    }
}
