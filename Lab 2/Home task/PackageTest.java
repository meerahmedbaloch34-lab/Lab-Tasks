class Package {
    protected String senderName, senderAddress, senderCity, senderState, senderZIP;
    protected String recipientName, recipientAddress, recipientCity, recipientState, recipientZIP;
    protected double weight;       // in ounces
    protected double costPerOunce; // per ounce

    Package(String senderName, String senderAddress, String senderCity, String senderState, String senderZIP,
            String recipientName, String recipientAddress, String recipientCity, String recipientState, String recipientZIP,
            double weight, double costPerOunce) {

        this.senderName = senderName;
        this.senderAddress = senderAddress;
        this.senderCity = senderCity;
        this.senderState = senderState;
        this.senderZIP = senderZIP;

        this.recipientName = recipientName;
        this.recipientAddress = recipientAddress;
        this.recipientCity = recipientCity;
        this.recipientState = recipientState;
        this.recipientZIP = recipientZIP;

        if (weight > 0)
            this.weight = weight;
        else
            throw new IllegalArgumentException("Weight must be positive.");

        if (costPerOunce > 0)
            this.costPerOunce = costPerOunce;
        else
            throw new IllegalArgumentException("Cost per ounce must be positive.");
    }

    public double calculateCost() {
        return weight * costPerOunce;
    }
}

class TwoDayPackage extends Package {
    private double flatFee;

    TwoDayPackage(String senderName, String senderAddress, String senderCity, String senderState, String senderZIP,
                  String recipientName, String recipientAddress, String recipientCity, String recipientState, String recipientZIP,
                  double weight, double costPerOunce, double flatFee) {
        super(senderName, senderAddress, senderCity, senderState, senderZIP,
              recipientName, recipientAddress, recipientCity, recipientState, recipientZIP,
              weight, costPerOunce);
        if (flatFee >= 0)
            this.flatFee = flatFee;
        else
            throw new IllegalArgumentException("Flat fee must be non-negative.");
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() + flatFee;
    }
}

class OvernightPackage extends Package {
    private double additionalFeePerOunce;

    OvernightPackage(String senderName, String senderAddress, String senderCity, String senderState, String senderZIP,
                     String recipientName, String recipientAddress, String recipientCity, String recipientState, String recipientZIP,
                     double weight, double costPerOunce, double additionalFeePerOunce) {
        super(senderName, senderAddress, senderCity, senderState, senderZIP,
              recipientName, recipientAddress, recipientCity, recipientState, recipientZIP,
              weight, costPerOunce);
        if (additionalFeePerOunce >= 0)
            this.additionalFeePerOunce = additionalFeePerOunce;
        else
            throw new IllegalArgumentException("Additional fee per ounce must be non-negative.");
    }

    @Override
    public double calculateCost() {
        return weight * (costPerOunce + additionalFeePerOunce);
    }
}

public class PackageTest {
    public static void main(String[] args) {
        Package standardPackage = new Package(
            "Ali", "Street 1", "Karachi", "Sindh", "74200",
            "Ahmed", "Street 2", "Lahore", "Punjab", "54000",
            10, 5
        );

        TwoDayPackage twoDay = new TwoDayPackage(
            "Sara", "Street 3", "Islamabad", "ICT", "44000",
            "Hassan", "Street 4", "Peshawar", "KPK", "25000",
            15, 4, 20
        );

        OvernightPackage overnight = new OvernightPackage(
            "Zain", "Street 5", "Quetta", "Balochistan", "87300",
            "Hina", "Street 6", "Faisalabad", "Punjab", "38000",
            8, 6, 2
        );

        System.out.println("Standard Package Cost: Rs " + standardPackage.calculateCost());
        System.out.println("Two-Day Package Cost: Rs " + twoDay.calculateCost());
        System.out.println("Overnight Package Cost: Rs " + overnight.calculateCost());
    }
}
