import java.util.Scanner;

class Electricity {
    protected double units;

    Electricity() {
        units = 0;
    }

    Electricity(double units) {
        this.units = units;
    }

    public double Bill() {
        double cost;
        if (units <= 100) {
            cost = units * 0.50; // 50 P per unit = 0.50 Rs
        } else {
            cost = 100 * 0.50 + (units - 100) * 0.60;
        }
        return cost;
    }
}

class More_Electricity extends Electricity {

    More_Electricity(double units) {
        super(units);
    }

    @Override
    public double Bill() {
        double baseCost = super.Bill();
        if (baseCost > 250) {
            double surcharge = (baseCost - 250) * 0.15;
            baseCost += surcharge;
        }
        return baseCost;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        double unitsConsumed = sc.nextDouble();

        More_Electricity bill = new More_Electricity(unitsConsumed);
        double totalBill = bill.Bill();

        System.out.printf("Total Electricity Bill: Rs. %.2f\n", totalBill);
    }
}
