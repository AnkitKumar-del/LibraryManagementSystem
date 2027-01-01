import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        BookManagementService bookService = new BookManagementService();

        IssueService issueService = new IssueService();

        ReturnService returnService = new ReturnService();

        DisplayService displayService = new DisplayService();

        int choice;
        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Display Available Books");
            System.out.println("6. Display All Books");
            System.out.println("7. Display Issued Books");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    bookService.addBook(library, id, title, author);
                    break;

                case 2:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Title: ");
                    title = sc.nextLine();

                    System.out.print("Enter New Author: ");
                    author = sc.nextLine();

                    bookService.updateBook(library, id, title, author );
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String student = sc.nextLine();

                    issueService.issueBook(library, id, student);
                    break;
                case 4:
                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();
                    returnService.returnBook(library, id);

                    break;
                case 5:
                    displayService.displayAvailableBooks(library);
                    break;
                case 6:
                    displayService.displayAllBooks(library);
                    break;
                case 7:
                    displayService.displayIssuedBooks(library);
                    break;
                case 0:
                    System.out.println("Thank you for visiting our library!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
