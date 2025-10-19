package domain;

import java.util.List;

public class Patron {
    private String id;
    private String name;
    private List<String> borrowedBookIds;
    private List<String> reservedBooks;




    public Patron(String id, String name, List<String> borrowedBookIds, List<String> reservedBooks){
        this.id = id;
        this.name = name;
        this.borrowedBookIds = borrowedBookIds;
        this.reservedBooks = reservedBooks;
    }

    public String getId() {
        return id;
    }



    public String getName() {
        return name;
    }



    public List<String> getBorrowedBookIds() {
        return borrowedBookIds;
    }


//
//    public List<String> getReservedBooks() {
//        return reservedBooks;
//    }



    public void borrowBook(String isbn) { borrowedBookIds.add(isbn); }
    public void returnBook(String isbn) { borrowedBookIds.remove(isbn); }
    public void reserveBook(String isbn) { reservedBooks.add(isbn); }

    @Override
    public String toString() {
        return "Patron{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", borrowedBookIds=" + borrowedBookIds +
//                ", reservedBooks=" + reservedBooks +
                '}';
    }
}
