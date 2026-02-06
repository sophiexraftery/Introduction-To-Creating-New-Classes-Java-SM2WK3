public class Exercise5
{
    public static void main(String[] args)
    {
        PersonalInformation person1 = new PersonalInformation();
        PersonalInformation person2 = new PersonalInformation();
        PersonalInformation person3 = new PersonalInformation();

        // My information
        person1.setName("Joe Mahoney");
        person1.setAge(27);
        person1.setAddress("724 22nd Street");
        person1.setPhone("(555) 555-1234");

        // Friend #1
        person2.setName("Geri Rose");
        person2.setAge(24);
        person2.setAddress("149 East Bay Street");
        person2.setPhone("(555) 555-5678");

        // Friend #2
        person3.setName("John Carbonni");
        person3.setAge(28);
        person3.setAddress("22 King Street");
        person3.setPhone("(555) 555-0123");

        System.out.println("Person 1:");
        System.out.println("Name: " + person1.getName());
        System.out.println("Age: " + person1.getAge());
        System.out.println("Address: " + person1.getAddress());
        System.out.println("Phone: " + person1.getPhone());

        System.out.println("\nPerson 2:");
        System.out.println("Name: " + person2.getName());
        System.out.println("Age: " + person2.getAge());
        System.out.println("Address: " + person2.getAddress());
        System.out.println("Phone: " + person2.getPhone());

        System.out.println("\nPerson 3:");
        System.out.println("Name: " + person3.getName());
        System.out.println("Age: " + person3.getAge());
        System.out.println("Address: " + person3.getAddress());
        System.out.println("Phone: " + person3.getPhone());
    }
}
