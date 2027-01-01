public class DisplayService {

    public void displayAllBooks(Library library) {

        if (library.getBooks().isEmpty()) {
            System.out.println("No books in library!");
            return;
        }

        for (Book book : library.getBooks()) {
            book.display();
        }
    }

    public void displayAvailableBooks(Library library) {

        boolean found = false;

        for (Book book : library.getBooks()) {

            if (!book.isAvailable()) {
                book.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available books!");
        }
    }

    public void displayIssuedBooks(Library library) {

        boolean found = false;

        for (Book book : library.getBooks()) {

            if (!book.isAvailable()) {
                book.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No issued books!");
        }
    }
}