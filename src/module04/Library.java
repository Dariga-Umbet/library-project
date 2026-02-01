package module04;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerReader(Reader reader) {
        readers.add(reader);
    }

    public void giveBook(Book book, Reader reader) {
        if (book.isAvailable()) {
            book.take();
            System.out.println("Book given to " + reader.getName());
        } else {
            System.out.println("Book not available");
        }
    }

    public void returnBook(Book book) {
        book.giveBack();
        System.out.println("Book returned");
    }
}
