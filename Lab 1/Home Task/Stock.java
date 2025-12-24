class Stock {

    String symbol;
    String name;
    double previousClosingPrice;
    double currentPrice;

    Stock(String s, String n) {
        symbol = s;
        name = n;
    }

    double getChangePercent() {
        return ((currentPrice - previousClosingPrice) / previousClosingPrice) * 100;
    }

    public static void main(String[] args) {
        Stock s = new Stock("ORCL", "Oracle Corporation");
        s.previousClosingPrice = 34.5;
        s.currentPrice = 34.35;

        System.out.println("Price-change percentage: " + s.getChangePercent());
    }
}
