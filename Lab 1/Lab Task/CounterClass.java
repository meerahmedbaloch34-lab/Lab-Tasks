class CounterClass {

    static int count = 0;

    CounterClass() {
        count++;
        System.out.println("I am object no. " + count);
    }

    static void displayCount() {
        System.out.println("Total number of objects created: " + count);
    }

    public static void main(String[] args) {
        CounterClass obj1 = new CounterClass();
        CounterClass obj2 = new CounterClass();
        CounterClass obj3 = new CounterClass();

        CounterClass.displayCount();
    }
}
