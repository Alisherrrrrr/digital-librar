public class Main {
    public static void main(String[] args) {
        Library library = new Library("Central Library");

        Book book1 = new Book("Dandelion Wine", "Bradbury", 1866);
        Book book2 = new Book("War and Peaces", "Tolstoy", 1869);
        Book book3 = new Book("Idiot", "Dostoevsky", 1869);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        LibraryUser user1 = new LibraryUser("Aigerim", 1);
        LibraryUser user2 = new LibraryUser("Dias", 2);

        library.printBooks();
        user1.printInfo();
        user2.printInfo();

        System.out.println();
        user1.borrowBook(book1);
        user2.borrowBook(book1);
        user2.borrowBook(book2);
        user1.returnBook(book1);
        user2.printInfo();

        System.out.println();
        System.out.println("book1 older than book2: " + book1.isOlderThan(book2));
        System.out.println("book2 and book3 same year: " + (book2.getYear() == book3.getYear()));
        System.out.println("book1 and book3 same author: " + book1.getAuthor().equals(book3.getAuthor()));

        System.out.println();
        library.findByAuthor("Dostoevsky");
    }
}
