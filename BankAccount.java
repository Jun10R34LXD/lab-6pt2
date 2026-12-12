
/**
 * BankAccount models a savings account. It tracks the current balance along
 * with the running totals of deposits, withdrawals, and interest earned. Users
 * supply an annual percentage rate (APR), which is stored as a monthly rate.
 *
 * @author Luis Castillo
 * @since 12/01/2026
 * @version v1.0
 */
public class BankAccount {
    
    private double balance;

    private double deposit;

    private double withdraw;

    private double interest;
  
    private double monthlyIntRate;

    public BankAccount() {
        monthlyIntRate = 0.044 / 12;
    }

    public BankAccount(int inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    public BankAccount(double inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    public void makeDeposit(double add) {
        balance += add;
        deposit += add;
    }

    public void makeDeposit(int add) {
        balance += add;
        deposit += add;
    }

    public void makeWithdraw(double sub) {
        balance -= sub;
        withdraw += sub;
    }

    public void makeWithdraw(int sub) {
        balance -= sub;
        withdraw += sub;
    }

    public void calcInterest() {
        if (balance > 0) {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }

    public double getBalance() {
        return balance;
    }

    public double getDeposit() {
        return deposit;
    }

    public double getWithdraw() {
        return withdraw;
    }

    public double getInterest() {
        return interest;
    }
}