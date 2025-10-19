package service;

import domain.Book;

import java.lang.foreign.StructLayout;
import java.util.*;

public class BookService {

    // single responsibility principle this adheres that all responsibilties are relateed to the Bok service only
    private Map<String, Book> books = new HashMap<>();

    public boolean addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            return false; // book already exists
        }
        books.put(book.getIsbn(), book);
        return true;
    }
    public boolean removeBook(String isbn) {
        if (books.containsKey(isbn)) {
            books.remove(isbn);
            return true; // Book removed successfully
        } else {
            return false; // ISBN not found
        }
    }
    public void updateBook(Book book) {

        books.put(book.getIsbn(), book);

    }

    public List<Book> searchByTitle(String title) {
        List<Book> result =  new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase()))
                result.add(b);
        }
        return result;

    }
    public Book searchByIsbn(String isbn) {
       return books.get(isbn);
    }
    public Collection<Book> getAllBooks() { return books.values(); }

}
