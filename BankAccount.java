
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
    /** Current balance, updated by deposits, withdrawals, and interest. */
    private double balance;

    /** Total amount deposited over all months. */
    private double deposit;

    /** Total amount withdrawn over all months. */
    private double withdraw;

    /** Total interest earned over all months. */
    private double interest;

    /** Monthly interest rate (the annual rate divided by 12). */
    private double monthlyIntRate;

    /**
     * Creates an account with a default monthly interest rate of 4.4% APR
     * (0.044 / 12). Balance, deposit, withdraw, and interest all start at 0.
     */
    public BankAccount() {
        monthlyIntRate = 0.044 / 12;
    }

    /**
     * Creates an account with a whole-dollar starting balance.
     *
     * @param inBalance the starting balance in whole dollars
     * @param intRate   the annual interest rate as a percent (4.5 means 4.5%)
     */
    public BankAccount(int inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Creates an account with a starting balance that may include cents.
     *
     * @param inBalance the starting balance
     * @param intRate   the annual interest rate as a percent (4.5 means 4.5%)
     */
    public BankAccount(double inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Adds a deposit to the balance and to the total deposits.
     *
     * @param add the amount to deposit
     */
    public void makeDeposit(double add) {
        balance += add;
        deposit += add;
    }

    /**
     * Adds a whole-dollar deposit to the balance and to the total deposits.
     *
     * @param add the whole-dollar amount to deposit
     */
    public void makeDeposit(int add) {
        balance += add;
        deposit += add;
    }

    /**
     * Subtracts a withdrawal from the balance and adds it to the total withdrawals.
     *
     * @param sub the amount to withdraw
     */
    public void makeWithdraw(double sub) {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Subtracts a whole-dollar withdrawal from the balance and adds it to the
     * total withdrawals.
     *
     * @param sub the whole-dollar amount to withdraw
     */
    public void makeWithdraw(int sub) {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Calculates one month of interest (monthly rate times balance) and adds it
     * to the balance and to the total interest. No interest is calculated, so
     * nothing changes, unless the balance is greater than 0.
     */
    public void calcInterest() {
        if (balance > 0) {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }

    /**
     * Gets the current balance.
     *
     * @return the current balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the total amount deposited so far.
     *
     * @return the total deposits
     */
    public double getDeposit() {
        return deposit;
    }

    /**
     * Gets the total amount withdrawn so far.
     *
     * @return the total withdrawals
     */
    public double getWithdraw() {
        return withdraw;
    }

    /**
     * Gets the total interest earned so far.
     *
     * @return the total interest
     */
    public double getInterest() {
        return interest;
    }
}