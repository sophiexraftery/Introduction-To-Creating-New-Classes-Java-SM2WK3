public class SavingsAccount
{
    private double balance;
    private double annualInterestRate;

    // Setters
    public void setBalance(double b)
    {
        balance = b;
    }

    public void setAnnualInterestRate(double r)
    {
        annualInterestRate = r;
    }

    // Deposit
    public void deposit(double amount)
    {
        balance += amount;
    }

    // Withdraw
    public void withdraw(double amount)
    {
        balance -= amount;
    }

    // Add monthly interest
    public void addMonthlyInterest()
    {
        double monthlyRate = (annualInterestRate / 100) / 12;
        double interest = balance * monthlyRate;
        balance += interest;
    }

    // Get current balance
    public double getBalance()
    {
        return balance;
    }
}
