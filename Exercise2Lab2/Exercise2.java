public class Exercise2
{
	public static void main(String[] args)
	{
		//create an instance of the toy object, call it toy1
		Toy toy1 = new Toy();
		Toy toy2 = new Toy();
		Toy toy3 = new Toy();

		//using the setToyName method you created, set the name of the toy1 object to Spinner.
		toy1.setToyName("Spinner ");
		toy1.setToyPrice(10.99);
		toy2.setToyName("Baby Yoda ");
		toy2.setToyPrice(19.99);
		toy3.setToyName("Batmobile ");
		toy3.setToyPrice(35.49);

		System.out.print(toy1.getToyName());
		System.out.println(toy1.getToyPrice());
		System.out.print(toy2.getToyName());
		System.out.println(toy2.getToyPrice());
		System.out.print(toy3.getToyName());
		System.out.println(toy3.getToyPrice());
	}
}