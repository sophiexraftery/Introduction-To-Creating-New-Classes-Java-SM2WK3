public class InvoiceItem
{
    private String id;
    private String description;
    private int quantity;
    private double unitPrice;

    public void setId(String i)
    {
        id = i;
    }

    public void setDescription(String d)
    {
        description = d;
    }

    public void setQuantity(int q)
    {
        if (q > 0)
            quantity = q;
        else
            quantity = 0;
    }

    public void setUnitPrice(double p)
    {
        if (p > 0)
            unitPrice = p;
        else
            unitPrice = 0.0;
    }

    public double getTotal()
    {
        return quantity * unitPrice;
    }
}
