public class Exercise2
{
    public static void main(String[] args)
    {
        InvoiceItem item = new InvoiceItem();

        item.setId("A100");
        item.setDescription("Hammer");
        item.setQuantity(-5);
        item.setUnitPrice(15.0);

        System.out.println("Quantity adjusted total: " + item.getTotal()); // 0.0

        item.setQuantity(10);
        System.out.println("New total: " + item.getTotal()); // 150.0
    }
}
