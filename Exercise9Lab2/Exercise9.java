import java.util.Scanner;

public class Exercise9
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        Payroll employee = new Payroll();

        System.out.print("Enter the employee's name: ");
        String name = input.nextLine();
        employee.setName(name);

        System.out.print("Enter the employee's ID number: ");
        int id = input.nextInt();
        employee.setIdNumber(id);

        System.out.print("Enter the employee's hourly pay rate: ");
        double rate = input.nextDouble();
        employee.setHourlyPayRate(rate);

        System.out.print("Enter the number of hours worked by the employee: ");
        double hours = input.nextDouble();
        employee.setHoursWorked(hours);

        System.out.println("\nEmployee Payroll Data");
        System.out.println("Name: " + employee.getName());
        System.out.println("Id Number: " + employee.getIdNumber());
        System.out.println("Hourly pay rate: " + employee.getHourlyPayRate());
        System.out.println("Hours worked: " + employee.getHoursWorked());
        System.out.println("Gross pay: eur " + employee.getGrossPay());
    }
}
