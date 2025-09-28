package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class User {
    private int id;
    private String name;
    private List<Book> borrowedBooks;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
        book.setIssued(true);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
        book.setIssued(false);
    }

    @Override
    public String toString() {
        return "User ID: " + id + ", Name: " + name + ", Borrowed Books: " + borrowedBooks.size();
    }
}

