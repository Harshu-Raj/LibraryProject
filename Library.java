import java.io.*;
import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    // ==== BOOK OPERATIONS ====
    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void saveBooksToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("books.txt"))) {
            for (Book book : books) {
                pw.println(book.getId() + "," + book.getTitle() + "," + book.getAuthor());
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    public void loadBooksFromFile() {
        books.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("books.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 3) {
                    books.add(new Book(Integer.parseInt(data[0]), data[1], data[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("No books file found, starting fresh.");
        }
    }

    // ==== USER OPERATIONS ====
    public void registerUser(User user) {
        users.add(user);
    }

    public List<User> getUsers() {
        return users;
    }

    public void saveUsersToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("users.txt"))) {
            for (User user : users) {
                pw.println(user.getId() + "," + user.getName());
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    public void loadUsersFromFile() {
        users.clear();
        try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2) {
                    users.add(new User(Integer.parseInt(data[0]), data[1]));
                }
            }
        } catch (IOException e) {
            System.out.println("No users file found, starting fresh.");
        }
    }
}
