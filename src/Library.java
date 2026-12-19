import java.util.ArrayList;

public class Library {
    private String name;
    private ArrayList<Book> books;

    public Library() {
        name = "Library";
        books = new ArrayList<>();
    }

    public Library(String name) {
        this.name = name;
        books = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ArrayList<Book> getBooks() { return books; }

    public void addBook(Book book) {
        books.add(book);
    }

    public void printBooks() {
        System.out.println("Books in " + name + ":");
        for (Book b : books) {
            b.printInfo();
        }
    }

    public void findByAuthor(String author) {
        System.out.println("Books by " + author + ":");
        for (Book b : books) {
            if (b.getAuthor().equals(author)) {
                b.printInfo();
            }
        }
    }
}
