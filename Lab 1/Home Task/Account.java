/*-------------------------------------
|              Account               |
-------------------------------------
| - id: int                          |
| - balance: double                  |
| - annualInterestRate: double       |
| - dateCreated: Date                |
-------------------------------------
| + Account()                        |
| + Account(id: int, balance: double)|
| + getId(): int                      |
| + setId(id: int): void              |
| + getBalance(): double              |
| + setBalance(balance: double): void |
| + getAnnualInterestRate(): double   |
| + setAnnualInterestRate(rate: double): void |
| + getDateCreated(): Date            |
| + getMonthlyInterestRate(): double  |
| + getMonthlyInterest(): double      |
| + withdraw(amount: double): void    |
| + deposit(amount: double): void     |
-------------------------------------*/

import java.util.Date;

class Account {

    private int id = 0;
    private double balance = 0;
    private static double annualInterestRate = 0;
    private Date dateCreated;

    Account() {
        dateCreated = new Date();
    }

    Account(int id, double balance) {
        this.id = id;
        this.balance = balance;
        dateCreated = new Date();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public static double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public static void setAnnualInterestRate(double rate) {
        annualInterestRate = rate;
    }

    public Date getDateCreated() {
        return dateCreated;
    }

    public double getMonthlyInterestRate() {
        return annualInterestRate / 12;
    }

    public double getMonthlyInterest() {
        return balance * (getMonthlyInterestRate() / 100);
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public static void main(String[] args) {
        Account a1 = new Account(1122, 20000);
        Account.setAnnualInterestRate(4.5);

        a1.withdraw(2500);
        a1.deposit(3000);

        System.out.println("Balance: " + a1.getBalance());
        System.out.println("Monthly Interest: " + a1.getMonthlyInterest());
        System.out.println("Date Created: " + a1.getDateCreated());
    }
}
