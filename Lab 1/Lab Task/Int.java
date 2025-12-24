class Int {

    int value;

    void setZero() {
        value = 0;
    }

    void setValue(int v) {
        value = v;
    }

    void display() {
        System.out.println("Value is: " + value);
    }

    public static void main(String[] args) {
        Int obj = new Int();
        obj.setZero();
        obj.display();
        obj.setValue(25);
        obj.display();
    }
}
