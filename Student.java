package q1;

import java.util.ArrayList;
import java.util.List;

public class Student extends User
{
    private List<String> borrowedBooks;
    
    public Student(String userId, String name) 
    {
        super(userId, name);
        this.borrowedBooks = new ArrayList<>();
    }

    public String getType() 
    {
        return "Student";
    }
    
    public void borrowBook(String bookId) 
    {
        if (!borrowedBooks.contains(bookId)) {
            borrowedBooks.add(bookId);
        }
    }
    
    public void returnBook(String bookId) 
    {
        borrowedBooks.remove(bookId);
    }
    
    public List<String> getBorrowedBooks() 
    {
        return borrowedBooks;
    }
    
    @Override
    public String toCSV() 
    {
        StringBuilder sb = new StringBuilder(super.toCSV());
        if (!borrowedBooks.isEmpty()) {
            sb.append(",");
            for (int i = 0; i < borrowedBooks.size(); i++) {
                sb.append(borrowedBooks.get(i));
                if (i < borrowedBooks.size() - 1) {
                    sb.append("|");
                }
            }
        }
        return sb.toString();
    }
    
    public static Student fromCSV(String[] parts) 
    {
        Student student = new Student(parts[0], parts[1]);
        if (parts.length > 3) {
            String[] books = parts[3].split("\\|");
            for (String book : books) {
                student.borrowBook(book);
            }
        }
        return student;
    }
}
