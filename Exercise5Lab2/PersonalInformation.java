/*
Design a class that holds the following personal data: name, address, age, and phone number.
Write appropriate getter/accessor and setter/mutator methods. Demonstrate the class by writing a
program that creates three instances
*/
public class PersonalInformation
{
    private String name;
    private int age;
    private String address;
    private String phone;

    public void setName(String n)
    {
        name = n;
    }

    public void setAge(int a)
    {
        age = a;
    }

    public void setAddress(String a)
    {
        address = a;
    }

    public void setPhone(String p)
    {
        phone = p;
    }

    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }

    public String getAddress()
    {
        return address;
    }

    public String getPhone()
    {
        return phone;
    }
}
