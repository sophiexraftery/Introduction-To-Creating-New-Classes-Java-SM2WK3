import java.util.Scanner;

public class Exercise13
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the radius of a circle: ");
        double r = keyboard.nextDouble();

        // Create Circle object
        Circle c = new Circle();
        c.setRadius(r);

        // Display results
        System.out.printf("The circle's area is %.2f\n", c.getArea());
        System.out.printf("The circle's diameter is %.2f\n", c.getDiameter());
        System.out.printf("The circle's circumference is %.2f\n", c.getCircumference());
    }
}
