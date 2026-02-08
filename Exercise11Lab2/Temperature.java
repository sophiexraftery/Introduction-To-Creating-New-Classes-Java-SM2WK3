public class Temperature
{
    private double ftemp;

    // Sets the Fahrenheit temperature
    public void setFahrenheit(double f)
    {
        ftemp = f;
    }

    // Returns Fahrenheit (no conversion)
    public double getFahrenheit()
    {
        return ftemp;
    }

    // Converts to Celsius
    public double getCelsius()
    {
        return 0.55555 * (ftemp - 32);
    }

    // Converts to Kelvin
    public double getKelvin()
    {
        return (0.55555 * (ftemp - 32)) + 273;
    }
}
