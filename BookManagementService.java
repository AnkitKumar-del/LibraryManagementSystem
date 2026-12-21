public class BookManagementService {
    public void addBook(Library library, int id,String title, String author) {
        if (library.findBook(id) != null) {
            System.out.println("Book ID already exists!");
            return;
        }

        Book book = new Book(id, title, author);
        library.getBooks().add(book);

        System.out.println("Book added successfully!");
    }

    public void updateBook(Library library, int id, String title, String author) {
        Book book = library.findBook(id);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Cannot update an issued book!");
            return;
        }

        book.setTitle(title);
        book.setAuthor(author);

        System.out.println("Book updated successfully!");
    }
}