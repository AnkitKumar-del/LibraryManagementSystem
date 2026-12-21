public class IssueService {

    public void issueBook(Library library, int id,
                          String studentName) {

        Book book = library.findBook(id);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
            return;
        }

        if (studentName == null || studentName.trim().isEmpty()) {
            System.out.println("Invalid student name!");
            return;
        }

        book.setIssuedTo(studentName);

        System.out.println("Book issued successfully to "
                           + studentName);
    }
}