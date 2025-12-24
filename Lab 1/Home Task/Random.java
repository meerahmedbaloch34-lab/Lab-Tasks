import java.util.Random;

class Random50 {
    public static void main(String[] args) {
        Random r = new Random(1000);

        // Loop to print first 50 random integers
        for (int i = 0; i < 50; i++) {
            int num = r.nextInt(100);  // 0 to 99
            System.out.println(num);
        }
    }
}
