class Computer {
    protected int wordSize;      // in bits
    protected int memorySize;    // in MB
    protected int storageSize;   // in MB
    protected int speed;         // in MHz

    // Default constructor
    Computer() {
        wordSize = 0;
        memorySize = 0;
        storageSize = 0;
        speed = 0;
    }

    // Parameterized constructor
    Computer(int wordSize, int memorySize, int storageSize, int speed) {
        this.wordSize = wordSize;
        this.memorySize = memorySize;
        this.storageSize = storageSize;
        this.speed = speed;
    }

    // Display function
    public void display() {
        System.out.println("Word Size (bits): " + wordSize);
        System.out.println("Memory Size (MB): " + memorySize);
        System.out.println("Storage Size (MB): " + storageSize);
        System.out.println("Speed (MHz): " + speed);
    }
}

class Laptop extends Computer {
    private double length;   // in cm
    private double width;    // in cm
    private double height;   // in cm
    private double weight;   // in kg

    // Default constructor
    Laptop() {
        super();
        length = 0;
        width = 0;
        height = 0;
        weight = 0;
    }

    // Parameterized constructor
    Laptop(int wordSize, int memorySize, int storageSize, int speed,
           double length, double width, double height, double weight) {
        super(wordSize, memorySize, storageSize, speed);
        this.length = length;
        this.width = width;
        this.height = height;
        this.weight = weight;
    }

    // Display function
    @Override
    public void display() {
        super.display();
        System.out.println("Length (cm): " + length);
        System.out.println("Width (cm): " + width);
        System.out.println("Height (cm): " + height);
        System.out.println("Weight (kg): " + weight);
    }

    public static void main(String[] args) {
        // Example object
        Laptop l = new Laptop(64, 8192, 512000, 3200, 35.0, 24.0, 2.0, 1.5);

        System.out.println("Laptop Details:");
        l.display();
    }
}
