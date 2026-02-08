public class Circle
{
    private double radius;

    // constant
    public final double PI = 3.14159;

    // Mutator
    public void setRadius(double r)
    {
        radius = r;
    }

    // Accessor
    public double getRadius()
    {
        return radius;
    }

    // Area
    public double getArea()
    {
        return PI * radius * radius;
    }

    // Diameter
    public double getDiameter()
    {
        return radius * 2;
    }

    // Circumference
    public double getCircumference()
    {
        return 2 * PI * radius;
    }
}
