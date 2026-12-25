public class Book {
    String title;
    String author;
    boolean isBorrowed;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    public String toString() {
        return title + " by " + author + " | Borrowed: " + isBorrowed;
    }
}
