
public class Book {

    private int id;
    private String title;
    private String author;
    private String issuedTo;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issuedTo = null;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public boolean isAvailable() {
        return issuedTo == null;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setIssuedTo(String studentName) {
        this.issuedTo = studentName;
    }

    public void display() {
        System.out.println(
            "ID: " + id +
            " | Title: " + title +
            " | Author: " + author +
            " | Status: " +
            (isAvailable() ? "Available" : "Issued to " + issuedTo)
        );
    }
}
