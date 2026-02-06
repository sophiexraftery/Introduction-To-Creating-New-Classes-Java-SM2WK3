/*
You will now need to create a Java program that creates a
single Square object called box1, similar to as shown below:
*/
public class Exercise1
{
	public static void main(String[] args)
	{
		//create an instance of the square object, call it box1
		Square box1 = new Square();
		Square shape1 = new Square();
		Square alpha = new Square();

		//using the setlength method you created, set the length of the box1 object to 10
		box1.setLength(10);
		shape1.setLength(55);
		alpha.setLength(512);

		System.out.println("Texting the Length Getter method");
		System.out.println("The box1 length is: " + box1.getLength());
		System.out.println("The shape1 length is " + shape1.getLength());
		System.out.println("The alpha length is " + alpha.getLength());

		System.out.println("\n");

		System.out.println("Testing the Area Getter Method");
		System.out.println("The box1 area is: " + box1.getArea());
		System.out.println("The shape1 area is: " + shape1.getArea());
		System.out.println("The alpha area is: " + alpha.getArea());
	}
}