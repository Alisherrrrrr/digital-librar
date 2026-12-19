import java.util.ArrayList;

public class LibraryUser {
    private String name;
    private int id;
    private ArrayList<Book> borrowedBooks;

    public LibraryUser() {
        name = "Guest";
        id = 0;
        borrowedBooks = new ArrayList<>();
    }

    public LibraryUser(String name, int id) {
        this.name = name;
        this.id = id;
        borrowedBooks = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public ArrayList<Book> getBorrowedBooks() { return borrowedBooks; }

    public void borrowBook(Book book) {
        if (book.isAvailable()) {
            book.setAvailable(false);
            borrowedBooks.add(book);
            System.out.println(name + " borrowed: " + book.getTitle());
        } else {
            System.out.println(book.getTitle() + " is not available");
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            book.setAvailable(true);
            borrowedBooks.remove(book);
            System.out.println(name + " returned: " + book.getTitle());
        } else {
            System.out.println(name + " does not have " + book.getTitle());
        }
    }

    public void printInfo() {
        System.out.println("User: " + name + " (id " + id + "), books: " + borrowedBooks.size());
    }
}
