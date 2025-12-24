import java.util.Scanner;

class Time {

    int hours;
    int minutes;
    int seconds;

    
    void readTime() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hours: ");
        hours = sc.nextInt();
        System.out.print("Enter minutes: ");
        minutes = sc.nextInt();
        System.out.print("Enter seconds: ");
        seconds = sc.nextInt();
    }

    
    void display24Hour() {
        System.out.println("24-hour format: " + hours + ":" + minutes + ":" + seconds);
    }

    
    void display12Hour() {
        int h = hours;
        String period = "AM";

        if (hours >= 12) {
            period = "PM";
        }
        if (hours > 12) {
            h = hours - 12;
        }
        if (hours == 0) {
            h = 12;
        }

        System.out.println("12-hour format: " + h + ":" + minutes + ":" + seconds + " " + period);
    }

    public static void main(String[] args) {
        Time t = new Time();
        t.readTime();
        t.display24Hour();
        t.display12Hour();
    }
}
