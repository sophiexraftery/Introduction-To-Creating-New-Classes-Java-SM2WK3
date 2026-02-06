public class Payroll
{
    private String name;
    private int idNumber;
    private double hourlyPayRate;
    private double hoursWorked;

    // setters
    public void setName(String n)
    {
        name = n;
    }

    public void setIdNumber(int id)
    {
        idNumber = id;
    }

    public void setHourlyPayRate(double rate)
    {
        hourlyPayRate = rate;
    }

    public void setHoursWorked(double hours)
    {
        hoursWorked = hours;
    }

    // getters
    public String getName()
    {
        return name;
    }

    public int getIdNumber()
    {
        return idNumber;
    }

    public double getHourlyPayRate()
    {
        return hourlyPayRate;
    }

    public double getHoursWorked()
    {
        return hoursWorked;
    }

    // calculation method
    public double getGrossPay()
    {
        return hourlyPayRate * hoursWorked;
    }
}
