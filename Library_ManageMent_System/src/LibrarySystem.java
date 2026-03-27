import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    
    private final static Library library = new Library();
    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. Register New Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Books");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addBook();
                case 2 -> addMember();
                case 3 -> library.displayAllBooks();
                case 4 -> library.displayAvailableBooks();
                case 5 -> searchBooks();
                case 6 -> borrowBook();
                case 7 -> returnBook();
                case 8 -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    private static void addBook() {
        System.out.println("\n=== ADD BOOK ===");
        System.out.print("ISBN: ");
        String isbn = scanner.nextLine();

        System.out.print("Title: ");
        String title = scanner.nextLine();

        System.out.print("Author: ");
        String author = scanner.nextLine();

        System.out.print("Genre: ");
        String genre = scanner.nextLine();

        library.addBook(new Book(isbn, title, author, genre));
        System.out.println("✅ Book added successfully!");
    }

    private static void addMember() {
        System.out.println("\n=== ADD MEMBER ===");
        System.out.print("Member ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Contact: ");
        String contact = scanner.nextLine();

        library.addMember(new Member(id, name, contact));
        System.out.println("✅ Member added successfully!");
    }

    private static void searchBooks() {
        System.out.print("Enter keyword: ");
        String keyword = scanner.nextLine();

        ArrayList<Book> results = library.searchBooks(keyword);

        if (results.isEmpty()) {
            System.out.println("❌ No books found!");
        } else {
            System.out.println("\nSearch Results:");
            for (Book b : results) {
                b.displayInfo();
            }
        }
    }

    private static void borrowBook() {
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Book ISBN: ");
        String isbn = scanner.nextLine();

        Member member = library.findMemberById(memberId);
        Book book = library.findBookByIsbn(isbn);

        if (member == null || book == null) {
            System.out.println("❌ Invalid member or book!");
            return;
        }

        if (member.borrowBook(book)) {
            System.out.println("✅ Book borrowed successfully!");
        } else {
            System.out.println("❌ Book not available!");
        }
    }

    private static void returnBook() {
        System.out.print("Member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Book ISBN: ");
        String isbn = scanner.nextLine();

        Member member = library.findMemberById(memberId);
        Book book = library.findBookByIsbn(isbn);

        if (member == null || book == null) {
            System.out.println("❌ Invalid member or book!");
            return;
        }

        if (member.returnBook(book)) {
            System.out.println("✅ Book returned successfully!");
        } else {
            System.out.println("❌ This book was not borrowed!");
        }
    }
}