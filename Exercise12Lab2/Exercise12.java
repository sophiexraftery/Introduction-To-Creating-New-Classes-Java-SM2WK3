public class Exercise12
{
    public static void main(String[] args)
    {
        // Create books
        Book book1 = new Book();
        book1.setTitle("Harry Potter");
        book1.setAuthor("J.K. Rowling");
        book1.setCheckedOut(false);

        Book book2 = new Book();
        book2.setTitle("The Catcher in the Rye");
        book2.setAuthor("J.D. Salinger");
        book2.setCheckedOut(false);

        Book book3 = new Book();
        book3.setTitle("The Great Gatsby");
        book3.setAuthor("F. Scott Fitzgerald");
        book3.setCheckedOut(false);

        Book book4 = new Book();
        book4.setTitle("To Kill a Mockingbird");
        book4.setAuthor("Harper Lee");
        book4.setCheckedOut(false);

        Book book5 = new Book();
        book5.setTitle("The Lord of the Rings");
        book5.setAuthor("J.R.R. Tolkien");
        book5.setCheckedOut(false);

        // Display
        displayBook("Book1", book1);
        displayBook("Book2", book2);
        displayBook("Book3", book3);
        displayBook("Book4", book4);
        displayBook("Book5", book5);

        // Example of checking out a book
        System.out.println("\nChecking out Book3...\n");
        book3.checkOut();

        displayBook("Book3", book3);
    }

    public static void displayBook(String label, Book b)
    {
        System.out.println(label + ": Title - " + b.getTitle()
                + ", Author - " + b.getAuthor()
                + ", Checked Out - " + b.isCheckedOut());
    }
}
