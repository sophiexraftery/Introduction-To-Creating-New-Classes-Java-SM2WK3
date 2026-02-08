import java.util.Scanner;

public class Exercise11
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a Fahrenheit temperature: ");
        double tempInput = keyboard.nextDouble();

        // Create Temperature object
        Temperature temp = new Temperature();
        temp.setFahrenheit(tempInput);

        // Display results
        System.out.printf("Celsius: %.2f\n", temp.getCelsius());
        System.out.printf("Kelvin : %.2f\n", temp.getKelvin());
    }
}
