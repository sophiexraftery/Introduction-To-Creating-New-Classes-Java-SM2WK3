/*
Design a class that holds the name of a toy. The class should be called Toy and have 2 fields – name and
price. Create getters and setters for each of these fields. Using this class, create 3 objects in the main
method
*/
public class Toy
{
	private String ToyName;
	private double ToyPrice;

	public void setToyName(String name)
	{
		ToyName = name;
	}

	public void setToyPrice(double price)
	{
		ToyPrice = price;
	}

	public String getToyName()
	{
		return ToyName;
	}

	public double getToyPrice()
	{
		return ToyPrice;
	}
}