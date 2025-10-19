package service;

import domain.Book;
import domain.Patron;

import java.util.HashMap;
import java.util.Map;

public class LendingService {


    private BookService bookService;
    private PatronService patronService;
//    private ReservationNotifier notifier;

    public LendingService(BookService bookService, PatronService patronService) {
        this.bookService = bookService;
        this.patronService = patronService;
//        this.notifier = notifier;
    }

    public void checkout(String isbn, String patronId) {
        Book book = bookService.searchByIsbn(isbn);
        Patron patron = patronService.getPatron(patronId);

        if (!book.isBorrowed()) {
            book.setBorrowed(true);
            patron.borrowBook(isbn);
//            LoggerUtil.log("Book checked out: " + book.getTitle());
        } else {
            patron.reserveBook(isbn);
//            notifier.registerObserver(() ->
//                    LoggerUtil.log("Reserved book now available: " + book.getTitle())
//            );
        }
    }

    public void returnBook(String isbn, String patronId) {
        Book book = bookService.searchByIsbn(isbn);
        Patron patron = patronService.getPatron(patronId);
        book.setBorrowed(false);
        patron.returnBook(isbn);
//        notifier.notifyObservers("Book returned: " + book.getTitle());
    }
}
