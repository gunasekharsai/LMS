package domain;

import java.util.Map;

public class LibraryBrach {
    private String branchId;
    private String name;
    private Map<String, Book> inventory;

    public LibraryBrach(String branchId, String name) {
        this.branchId = branchId;
        this.name = name;
    }

    public void addBook(Book book) { inventory.put(book.getIsbn(), book); }

    public void transferBook(String isbn, LibraryBrach destination) {
        Book book = inventory.remove(isbn);
        destination.addBook(book);
    }


    public Map<String, Book> getInventory() { return inventory; }


    @Override
    public String toString() {
        return "LibraryBrach{" +
                "branchId='" + branchId + '\'' +
                ", name='" + name + '\'' +
                ", inventory=" + inventory.size() +
                '}';
    }
}
