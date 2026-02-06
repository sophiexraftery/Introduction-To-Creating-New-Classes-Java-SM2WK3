/*
Design a class that holds the name of a mobile phone model. The class should be called Phone and have 3
fields – model, price and stock. Create getters and setters for each of these fields. Using this class, create
3 objects in the main method
*/
public class Phone
{
	private String PhoneName;
	private double PhonePrice;

	public void setPhoneName(String name)
	{
		PhoneName = name;
	}

	public void setPhonePrice(double price)
	{
		PhonePrice = price;
	}

	public String getPhoneName()
	{
		return PhoneName;
	}

	public double getPhonePrice()
	{
		return PhonePrice;
	}
}