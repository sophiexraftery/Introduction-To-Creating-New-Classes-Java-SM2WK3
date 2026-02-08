public class Exercise1
{
    public static void main(String[] args)
    {
        Airplane plane = new Airplane();

        plane.setFlightNumber("EI-101");

        plane.showStatus();

        plane.takeOff();
        plane.changeAltitude(5000);
        plane.showStatus();

        plane.land();
        plane.changeAltitude(-5500);
        plane.land();
        plane.showStatus();
    }
}
