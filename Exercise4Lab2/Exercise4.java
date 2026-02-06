public class Exercise4
{
	public static void main(String[] args)
	{
		//create an instance of the Item object, call it item1
		Item item1 = new Item();
		Item item2 = new Item();
		Item item3 = new Item();

		//using the setItemName method you created, set the name of the item1 object to Twix Bar.
		item1.setItemName("Twix Bar ");
		item1.setItemPrice(0.40);

		item2.setItemName("Daz Washing Powder 10Kg ");
		item2.setItemPrice(6.05);

		item3.setItemName("Colgate Toothpaste ");
		item3.setItemPrice(1.25);

//========================================================================//

		System.out.println("Product Details: ");
		System.out.println("Product 1 Name: " + item1.getItemName());
		System.out.println("Product 1 Cost Price: " + item1.getItemPrice());
		System.out.println("Product 1 Retail Price: " + item1.getItemRetailPrice());

		System.out.println("\n");

		System.out.println("Product 2 Name: " + item2.getItemName());
		System.out.println("Product 2 Cost Price: " + item2.getItemPrice());
		System.out.printf("Product 2 Retail Price: %.2f", item2.getItemRetailPrice());

		System.out.println("\n");

		System.out.println("Product 3 Name: " + item3.getItemName());
		System.out.println("Product 3 Cost Price: " + item3.getItemPrice());
		System.out.printf("Product 3 Retail Price: %.2f", item3.getItemRetailPrice());
	}
}