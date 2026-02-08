public class Book
{
    private String title;
    private String author;
    private boolean isCheckedOut;

    // Getters and setters
    public String getTitle()
    {
        return title;
    }

    public void setTitle(String t)
    {
        title = t;
    }

    public String getAuthor()
    {
        return author;
    }

    public void setAuthor(String a)
    {
        author = a;
    }

    public boolean isCheckedOut()
    {
        return isCheckedOut;
    }

    public void setCheckedOut(boolean c)
    {
        isCheckedOut = c;
    }

    // Behavior methods
    public void checkOut()
    {
        isCheckedOut = true;
    }

    public void checkIn()
    {
        isCheckedOut = false;
    }
}
