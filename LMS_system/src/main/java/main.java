
import domain.Book;
import domain.Patron;
import service.BookService;
import service.LendingService;
import service.PatronService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        LendingService lendingService = new LendingService(bookService, patronService);

        while (true) {
            System.out.println("\n====== LIBRARY MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Update Book");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Search Book by ISBN");
            System.out.println("6. Add Patron");
            System.out.println("7. Update Patron");
            System.out.println("8. Checkout Book");
            System.out.println("9. Return Book");
            System.out.println("10. View All Books");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1: // Add Book
                    System.out.print("Enter Title: ");
                    String t = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String a = sc.nextLine();
                    System.out.print("Enter ISBN: ");
                    String i = sc.nextLine();
                    System.out.print("Enter Year: ");
                    int y = sc.nextInt();
                    sc.nextLine();
                    boolean isbookAdded = bookService.addBook(new Book(t, a, i, y, false));
                    if(isbookAdded){
                        System.out.println("✅ Book Added!");
                    }else{
                        System.out.println("❌ Book with ISBN " + i + " already exists!");
                    }

                    break;

                case 2: // Remove Book
                    System.out.print("Enter ISBN: ");
                    String isbn =  sc.nextLine();
                    boolean isbookremoved  = bookService.removeBook(isbn);
                    if(isbookremoved){
                        System.out.println("✅ Book Removed!");
                    }
                    else{
                        System.out.println("❌ Book with ISBN " + isbn + " not found!");
                    }

                    break;

                case 3: // Update Book
                    System.out.print("Enter ISBN of book to update: ");
                    String updateIsbn = sc.nextLine();
                    Book oldBook = bookService.searchByIsbn(updateIsbn);
                    if (oldBook != null) {
                        System.out.print("New Title: ");
                        String nt = sc.nextLine();
                        System.out.print("New Author: ");
                        String na = sc.nextLine();
                        System.out.print("New Year: ");
                        int ny = sc.nextInt();
                        sc.nextLine();
                   bookService.updateBook(new Book(nt, na, updateIsbn, ny, oldBook.isBorrowed()));
                        System.out.println("✅ Book Updated!");
                    } else {
                        System.out.println("❌ Book not found!");
                    }
                    break;

                case 4: // Search by Title
                    System.out.print("Enter title: ");
                    List<Book> books = bookService.searchByTitle(sc.nextLine());
                    System.out.println("📌 Search Result:");
                    for (Book b : books) System.out.println(b);
                    break;

                case 5: // Search by ISBN
                    System.out.print("Enter ISBN: ");
                    System.out.println(bookService.searchByIsbn(sc.nextLine()));
                    break;

                case 6: // Add Patron
                    System.out.print("Enter Patron ID: ");
                    String pid = sc.nextLine();
                    System.out.print("Enter Patron Name: ");
                    String pname = sc.nextLine();
                    patronService.addPatron(new Patron(pid, pname, new ArrayList<>(), new ArrayList<>()));
                    System.out.println("✅ Patron Added!");
                    break;

                case 7: // Update Patron
                    System.out.print("Enter Patron ID: ");
                    String uid = sc.nextLine();
                    System.out.print("Enter new Patron Name: ");
                    String newName = sc.nextLine();
                    patronService.updatePatron(new Patron(uid, newName, new ArrayList<>(), new ArrayList<>()));
                    System.out.println("✅ Patron Updated!");
                    break;

                case 8: // Checkout
                    System.out.print("Enter ISBN: ");
                    String ci = sc.nextLine();
                    System.out.print("Enter Patron ID: ");
                    lendingService.checkout(ci, sc.nextLine());
                    System.out.println("✅ Book Checked Out!");
                    break;

                case 9: // Return
                    System.out.print("Enter ISBN: ");
                    String ri = sc.nextLine();
                    System.out.print("Enter Patron ID: ");
                    lendingService.returnBook(ri, sc.nextLine());
                    System.out.println("✅ Book Returned!");
                    break;

                case 10: // All Books
                    System.out.println("📚 All Books in Library:");
                    for (Book b : bookService.getAllBooks()) System.out.println(b);
                    break;

                case 0: // Exit
                    System.out.println("👋 Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid option!");
                    break;
            }
        }
    }




}
