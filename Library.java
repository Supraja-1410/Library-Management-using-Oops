package q1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;

public class Library {
    
    private HashMap<String, Book> books = new HashMap<>();
    private HashMap<String, User> users = new HashMap<>();

    public void addBook(String userId, Book book) throws Exception {
        User user = users.get(userId);
        if (user == null) {
            throw new Exception("Invalid User ID.");
        }
        
        if (!user.getType().equals("Librarian")) {
            throw new Exception("Only librarians can add books.");
        }
        
        books.put(book.getBookId(), book);
        saveDataToTextFiles();
    }

    public void registerUser(User user) 
    {
        if (!user.getUserId().matches("\\d{5}")) {
            System.out.println("User ID must be exactly 5 digits.");
            return;
        }
        users.put(user.getUserId(), user);
        saveDataToTextFiles();
    }

    public void borrowBook(String userId, String bookId) throws Exception {
        User user = users.get(userId);
        if (user == null) {
            throw new Exception("Invalid User ID.");
        }
        
        Book book = books.get(bookId);
        if (book == null || !book.isAvailable()) {
            throw new Exception("Book not available.");
        }
        
        book.borrowBook();
        
        if (user instanceof Student) {
            ((Student) user).borrowBook(bookId);
        }
        
        saveDataToTextFiles();
        System.out.println("Book borrowed successfully.");
    }

    public void returnBook(String userId, String bookId) throws Exception {
        User user = users.get(userId);
        if (user == null) {
            throw new Exception("Invalid User ID.");
        }
        
        Book book = books.get(bookId);
        if (book == null) {
            throw new Exception("Invalid Book ID.");
        }
        
        book.returnBook();
        
        if (user instanceof Student) {
            ((Student) user).returnBook(bookId);
        }
        
        saveDataToTextFiles();
        System.out.println("Book returned successfully.");
    }

    public void showAllBooks() {
        for (Book book : books.values()) {
            System.out.println(book);
        }
    }

    public void showAllUsers() {
        for (User user : users.values()) {
            System.out.println(user.getUserId() + " - " + user.getName() + " (" + user.getType() + ")");
        }
    }
    
    public void showBorrowedBooks(String userId) throws Exception {
        User user = users.get(userId);
        if (user == null) {
            throw new Exception("Invalid User ID.");
        }
        
        if (user instanceof Student) {
            Student student = (Student) user;
            List<String> borrowedBookIds = student.getBorrowedBooks();
            
            if (borrowedBookIds.isEmpty()) {
                System.out.println("You have not borrowed any books.");
                return;
            }
            
            System.out.println("Books borrowed by " + student.getName() + ":");
            for (String bookId : borrowedBookIds) {
                Book book = books.get(bookId);
                if (book != null) {
                    System.out.println("- " + book.getTitle() + " by " + book.getAuthor() + " (ID: " + bookId + ")");
                }
            }
        } else {
            throw new Exception("Only students can have borrowed books.");
        }
    }

    public void saveDataToTextFiles() {
        try (PrintWriter bw = new PrintWriter("books.txt");
             PrintWriter uw = new PrintWriter("users.txt")) {
            for (Book b : books.values()) {
                bw.println(b.toCSV());
            }
            for (User u : users.values()) {
                uw.println(u.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving text files: " + e.getMessage());
        }
    }

    public void loadDataFromTextFiles() {
        try (BufferedReader br = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                Book book = Book.fromCSV(line);
                books.put(book.getBookId(), book);
            }
        } catch (IOException e) {
            System.out.println("Book data not found.");
        }

        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                User user = User.fromCSV(line);
                users.put(user.getUserId(), user);
            }
        } catch (IOException e) {
            System.out.println("User data not found.");
        }

        System.out.println("Data loaded from text files.");
    }
}