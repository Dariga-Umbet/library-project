package module04;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private int count;

    public Book(String title, String author, String isbn, int count) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.count = count;
    }

    public boolean isAvailable() {
        return count > 0;
    }

    public void take() {
        if (count > 0) count--;
    }

    public void giveBack() {
        count++;
    }

    public String getTitle() {
        return title;
    }
}
