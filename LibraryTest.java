import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class LibraryTest {

    public static void main(String[] args) {

        Library library = new Library();
        BookManagementService bookService = new BookManagementService();
        IssueService issueService = new IssueService();
        ReturnService returnService = new ReturnService();
        DisplayService displayService = new DisplayService();

        // Test 1: Add book
        bookService.addBook(library, 101, "Java", "James Gosling");
        assert library.findBook(101) != null : "Add book failed";

        // Test 2: Duplicate book
        bookService.addBook(library, 101, "Python", "Guido");
        assert library.getBooks().size() == 1 : "Duplicate book test failed";

        // Test 3: Issue book
        issueService.issueBook(library, 101, "Rahul");
        assert !library.findBook(101).isAvailable() : "Issue book test failed";

        // Test 4: Return book
        returnService.returnBook(library, 101);
        assert library.findBook(101).isAvailable() : "Return book test failed";

        // Test 5: Update book
        bookService.updateBook(library, 101, "Advanced Java", "James Gosling");
        assert library.findBook(101).getTitle().equals("Advanced Java")
                : "Update book test failed";

        // Test 6: Available list shows only books that are not issued
        bookService.addBook(library, 102, "Python", "Guido");
        issueService.issueBook(library, 101, "Rahul");

        PrintStream console = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        displayService.displayAvailableBooks(library);
        System.setOut(console);

        String available = output.toString();
        assert available.contains("ID: 102") && !available.contains("ID: 101")
                : "Available books display test failed";

        System.out.println("All tests passed!");
    }
}
