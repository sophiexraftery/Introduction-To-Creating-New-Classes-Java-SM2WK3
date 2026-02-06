public class Exercise6
{
    public static void main(String[] args)
    {
        Car sportsCar = new Car();

        sportsCar.setYearModel(2004);
        sportsCar.setMake("Porsche");
        sportsCar.setSpeed(0);

        System.out.println("Current status of the car:");
        System.out.println("Year model: " + sportsCar.getYearModel());
        System.out.println("Make: " + sportsCar.getMake());
        System.out.println("Speed: " + sportsCar.getSpeed());

        // Accelerate the car five times
        System.out.println("\nAccelerating...");
        sportsCar.accelerate();
        sportsCar.accelerate();
        sportsCar.accelerate();
        sportsCar.accelerate();
        sportsCar.accelerate();

        System.out.println("Now the speed is " + sportsCar.getSpeed());

        // Brake the car five times
        System.out.println("\nBraking...");
        sportsCar.brake();
        sportsCar.brake();
        sportsCar.brake();
        sportsCar.brake();
        sportsCar.brake();

        System.out.println("Now the speed is " + sportsCar.getSpeed());
    }
}
