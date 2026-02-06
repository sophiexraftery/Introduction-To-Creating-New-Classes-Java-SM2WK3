public class Car
{
    private int yearModel;
    private String make;
    private int speed;

    // setters
    public void setYearModel(int y)
    {
        yearModel = y;
    }

    public void setMake(String m)
    {
        make = m;
    }

    public void setSpeed(int s)
    {
        speed = s;
    }

    // getters
    public int getYearModel()
    {
        return yearModel;
    }

    public String getMake()
    {
        return make;
    }

    public int getSpeed()
    {
        return speed;
    }

    // behaviour methods
    public void accelerate()
    {
        speed = speed + 5;
    }

    public void brake()
    {
        speed = speed - 5;
    }
}
