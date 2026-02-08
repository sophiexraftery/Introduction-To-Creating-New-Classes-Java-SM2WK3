import java.util.Scanner;

public class Exercise14
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        double totalDeposits = 0;
        double totalWithdrawals = 0;

        System.out.print("Enter the savings account's starting balance: ");
        double startBalance = keyboard.nextDouble();

        System.out.print("Enter the savings account's annual interest rate: ");
        double rate = keyboard.nextDouble();

        System.out.print("How many months have passed since the account was opened: ");
        int months = keyboard.nextInt();

        // Create object
        SavingsAccount account = new SavingsAccount();
        account.setBalance(startBalance);
        account.setAnnualInterestRate(rate);

        // Loop for each month
        for (int i = 1; i <= months; i++)
        {
            System.out.print("Enter the amount deposited during month " + i + ": ");
            double deposit = keyboard.nextDouble();
            account.deposit(deposit);
            totalDeposits += deposit;

            System.out.print("Enter the amount withdrawn during month " + i + ": ");
            double withdraw = keyboard.nextDouble();
            account.withdraw(withdraw);
            totalWithdrawals += withdraw;

            account.addMonthlyInterest();
        }

        double endingBalance = account.getBalance();
        double interestEarned = endingBalance - startBalance - totalDeposits + totalWithdrawals;

        // Display results
        System.out.printf("\nTotal deposited: eur %.2f\n", totalDeposits);
        System.out.printf("Total withdrawn: eur %.2f\n", totalWithdrawals);
        System.out.printf("Interest earned: eur %.2f\n", interestEarned);
        System.out.printf("Ending balance: eur %.2f\n", endingBalance);
    }
}
