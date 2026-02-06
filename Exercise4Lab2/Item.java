/*
Design a class that holds the following product data: product name and cost price.
Write appropriate accessor and mutator methods. Include a method called retailPrice that calculates the
retail price in the shops by adding 45% markup to the cost price. Demonstrate the class by writing a
program that creates four instances of it
*/
public class Item
{
	private String ItemName;
	private double ItemPrice;
	private double ItemRetailPrice;

	public void setItemName(String name)
	{
		ItemName = name;
	}

	public void setItemPrice(double price)
	{
		ItemPrice = price;
	}

	public String getItemName()
	{
		return ItemName;
	}

	public double getItemPrice()
	{
		return ItemPrice;
	}

	// THIS is the retailPrice method. no setter method for it because i still want to use the ItemPrice.
    public double getItemRetailPrice()
    {
        return ItemPrice * 1.45;
    }
}
