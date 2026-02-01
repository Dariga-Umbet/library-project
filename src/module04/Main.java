package module04;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();

        Book book = new Book("Clean Code", "Robert Martin", "123", 2);
        Reader reader = new Reader("Aruzhan", 1);

        library.addBook(book);
        library.registerReader(reader);

        library.giveBook(book, reader);
        library.returnBook(book);
    }
}
