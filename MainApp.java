import java.util.*;

// Book class
class Book {
    private int id;
    private String title;
    private String author;
    private boolean issued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }
    public void setIssued(boolean issued) { this.issued = issued; }

    @Override
    public String toString() {
        return "ID: " + id + ", Title: " + title + ", Author: " + author + ", Issued: " + issued;
    }
}

// Interface
interface Library {
    void addBook(Book book);
    void viewBooks();
    Book searchBook(int id);
    Book searchBook(String title); // Overloaded method (Polymorphism)
    void issueBook(int id);
    void returnBook(int id);
}

// Implementation
class LibraryImpl implements Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (Book b : books) {
                System.out.println(b);
            }
        }
    }

    public Book searchBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    public Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }

    public void issueBook(int id) {
        Book b = searchBook(id);
        if (b != null && !b.isIssued()) {
            b.setIssued(true);
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book not available for issue.");
        }
    }

    public void returnBook(int id) {
        Book b = searchBook(id);
        if (b != null && b.isIssued()) {
            b.setIssued(false);
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Invalid return attempt.");
        }
    }
}

// Main class
public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryImpl library = new LibraryImpl();

        while (true) {
            System.out.println("\n--- Library Management ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Search by (1) ID or (2) Title: ");
                    int opt = sc.nextInt(); sc.nextLine();
                    if (opt == 1) {
                        System.out.print("Enter ID: ");
                        int sid = sc.nextInt();
                        Book b = library.searchBook(sid);
                        System.out.println(b != null ? b : "Book not found.");
                    } else {
                        System.out.print("Enter Title: ");
                        String stitle = sc.nextLine();
                        Book b = library.searchBook(stitle);
                        System.out.println(b != null ? b : "Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Book ID to issue: ");
                    int iid = sc.nextInt();
                    library.issueBook(iid);
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int rid = sc.nextInt();
                    library.returnBook(rid);
                    break;

                case 6:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}