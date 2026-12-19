public class Book {
    private String title;
    private String author;
    private int year;
    private boolean available;
    public Book() {
        title = "Unknown";
        author = "Unknown";
        year = 0;
        available = true;
    }
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = true;
    }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public void printInfo() {
        System.out.println(title + " | " + author + " | " + year + " | available: " + available);
    }
    public boolean isOlderThan(Book other) {
        return this.year < other.year;
    }
}
