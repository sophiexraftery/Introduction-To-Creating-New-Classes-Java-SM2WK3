public class Exercise3
{
	public static void main(String[] args)
	{
		//create an instance of the phone object, call it phone1
		Phone phone1 = new Phone();
		Phone phone2 = new Phone();
		Phone phone3 = new Phone();

		//using the setPhoneName method you created, set the name of the phone1 object to Spinner.
		phone1.setPhoneName("Apple iPhone ");
		phone1.setPhonePrice(599.99);
		phone2.setPhoneName("Samsung S20 ");
		phone2.setPhonePrice(549.99);
		phone3.setPhoneName("Nokia 5310 ");
		phone3.setPhonePrice(95.00);

		System.out.print(phone1.getPhoneName());
		System.out.println(phone1.getPhonePrice());
		System.out.print(phone2.getPhoneName());
		System.out.println(phone2.getPhonePrice());
		System.out.print(phone3.getPhoneName());
		System.out.println(phone3.getPhonePrice());
	}
}