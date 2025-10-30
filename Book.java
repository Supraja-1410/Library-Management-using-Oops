package q1;

public class Book{
    private String title;
    private String author;
    private String bookId;
    private boolean isAvailable;
    private int copies;

    public Book(String title, String author, String bookId, int copies) {
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.copies = copies;
        this.isAvailable = copies > 0;
    }

    public String getBookId() 
    {
        return bookId;
    }
    
    public String getTitle()
    {
        return title;
    }
    
    public String getAuthor()
    {
        return author;
    }

    public boolean isAvailable() 
    {
        return copies > 0;
    }

    public void borrowBook() 
    {
        if (copies > 0) 
        {
            copies--;
        }
        isAvailable = copies > 0;
    }

    public void returnBook() 
    {
        copies++;
        isAvailable = true;
    }

    public String toCSV() 
    {
        return bookId + "," + title + "," + author + "," + isAvailable + "," + copies;
    }

    public static Book fromCSV(String line) 
    {
        String[] parts = line.split(",");
        Book book = new Book(parts[1], parts[2], parts[0], Integer.parseInt(parts[4]));
        book.isAvailable = Boolean.parseBoolean(parts[3]);
        return book;
    }

    @Override
    public String toString() 
    {
        return bookId + " - " + title + " by " + author + " (Available: " + copies + ")";
    }
}