public class Airplane
{
    private String flightNumber;
    private int altitude = 0;
    private int speed = 0;

    public void setFlightNumber(String fn)
    {
        flightNumber = fn;
    }

    public void takeOff()
    {
        if (altitude == 0)
        {
            System.out.println(flightNumber + " is taking off ...");
            speed = 200;
            altitude = 1000;
        }
        else
        {
            System.out.println(flightNumber + " is already airborne.");
        }
    }

    public void changeAltitude(int change)
    {
        if (altitude == 0)
        {
            System.out.println("Cannot change altitude while on the ground.");
            return;
        }

        altitude += change;

        if (altitude < 0)
        {
            altitude = 0;
        }

        System.out.println(flightNumber + " altitude adjusted to " + altitude + " feet.");
    }

    public void land()
    {
        if (altitude < 2000 && altitude > 0)
        {
            System.out.println(flightNumber + " is landing ...");
            altitude = 0;
            speed = 0;
            System.out.println("Touchdown. Plane has stopped.");
        }
        else if (altitude >= 2000)
        {
            System.out.println(flightNumber + " is too high to land! Descend first.");
        }
        else
        {
            System.out.println(flightNumber + " is already on the ground.");
        }
    }

    public void showStatus()
    {
        System.out.println("--- Flight " + flightNumber + " ---");
        System.out.println("Altitude: " + altitude + " ft");
        System.out.println("Speed: " + speed + " knots");
        System.out.println("----------------------");
    }
}
