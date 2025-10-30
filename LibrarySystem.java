package q1;

import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        lib.loadDataFromTextFiles();

        boolean running = true;
        String currentUserId = null;
        
        while (running) {
            // Login system
            if (currentUserId == null) {
                System.out.println("\n--- Login Menu ---");
                System.out.println("1. Login");
                System.out.println("2. Register New User");
                System.out.println("0. Exit");
                System.out.print("Choose an option: ");
                int choice = sc.nextInt();
                sc.nextLine();
                
                switch (choice) {
                    case 1:
                        System.out.print("Enter User ID: ");
                        currentUserId = sc.nextLine();
                        System.out.println("Logged in successfully.");
                        break;
                    case 2:
                        registerNewUser(sc, lib);
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
                continue;
            }
            
            // Main menu after login
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Book (Librarians Only)");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Show All Books");
            System.out.println("5. Show All Users");
            System.out.println("6. Show My Borrowed Books");
            System.out.println("7. Logout");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1:
                        addBook(sc, lib, currentUserId);
                        break;
                    case 2:
                        borrowBook(sc, lib, currentUserId);
                        break;
                    case 3:
                        returnBook(sc, lib, currentUserId);
                        break;
                    case 4:
                        lib.showAllBooks();
                        break;
                    case 5:
                        lib.showAllUsers();
                        break;
                    case 6:
                        lib.showBorrowedBooks(currentUserId);
                        break;
                    case 7:
                        currentUserId = null;
                        System.out.println("Logged out successfully.");
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
        System.out.println("Thank you for using the Library Management System.");
    }
    
    private static void registerNewUser(Scanner sc, Library lib) {
        System.out.print("Enter User ID (5 digits): ");
        String userId = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Are you a Student or Librarian? ");
        String type = sc.nextLine().toLowerCase();
        if (type.equals("student")) {
            lib.registerUser(new Student(userId, name));
            System.out.println("Student registered successfully.");
        } else if (type.equals("librarian")) {
            lib.registerUser(new Librarian(userId, name));
            System.out.println("Librarian registered successfully.");
        } else {
            System.out.println("Invalid user type.");
        }
    }
    
    private static void addBook(Scanner sc, Library lib, String userId) {
        try {
            System.out.print("Enter Book ID: ");
            String bookId = sc.nextLine();
            System.out.print("Enter Title: ");
            String title = sc.nextLine();
            System.out.print("Enter Author: ");
            String author = sc.nextLine();
            System.out.print("Enter Copies: ");
            int copies = sc.nextInt(); 
            sc.nextLine();
            lib.addBook(userId, new Book(title, author, bookId, copies));
            System.out.println("Book added successfully.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void borrowBook(Scanner sc, Library lib, String userId) {
        try {
            System.out.print("Enter Book ID to Borrow: ");
            String borrowBookId = sc.nextLine();
            lib.borrowBook(userId, borrowBookId);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void returnBook(Scanner sc, Library lib, String userId) {
        try {
            System.out.print("Enter Book ID to Return: ");
            String returnBookId = sc.nextLine();
            lib.returnBook(userId, returnBookId);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}