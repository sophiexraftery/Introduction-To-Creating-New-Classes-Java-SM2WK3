public class Exercise7
{
    public static void main(String[] args)
    {
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        Employee emp3 = new Employee();

        // Employee 1
        emp1.setName("Susan Meyers");
        emp1.setIdNumber(47899);
        emp1.setDepartment("Accounting");
        emp1.setPosition("Vice President");

        // Employee 2
        emp2.setName("Mark Jones");
        emp2.setIdNumber(39119);
        emp2.setDepartment("IT");
        emp2.setPosition("Programmer");

        // Employee 3
        emp3.setName("Joy Rogers");
        emp3.setIdNumber(81774);
        emp3.setDepartment("Manufacturing");
        emp3.setPosition("Engineer");

        System.out.println("Employee #1");
        System.out.println("Name: " + emp1.getName());
        System.out.println("ID Number: " + emp1.getIdNumber());
        System.out.println("Department: " + emp1.getDepartment());
        System.out.println("Position: " + emp1.getPosition());

        System.out.println("\nEmployee #2");
        System.out.println("Name: " + emp2.getName());
        System.out.println("ID Number: " + emp2.getIdNumber());
        System.out.println("Department: " + emp2.getDepartment());
        System.out.println("Position: " + emp2.getPosition());

        System.out.println("\nEmployee #3");
        System.out.println("Name: " + emp3.getName());
        System.out.println("ID Number: " + emp3.getIdNumber());
        System.out.println("Department: " + emp3.getDepartment());
        System.out.println("Position: " + emp3.getPosition());
    }
}
