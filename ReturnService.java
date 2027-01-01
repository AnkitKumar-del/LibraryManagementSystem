public class ReturnService {
    public void returnBook(Library library, int id) {
        Book book = library.findBook(id);
        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.isAvailable()) {
            System.out.println("This book was not issued!");
            return;
        }

        String studentName = book.getIssuedTo();

        book.setIssuedTo(null);

        System.out.println("Book returned successfully!");
        System.out.println("Returned by: " + studentName);
    }
}
