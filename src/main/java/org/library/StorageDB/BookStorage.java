package org.library.StorageDB;

import org.library.entity.Book;
import org.library.utility.BookStatus;

import java.util.HashMap;

public class BookStorage {
    private static BookStorage instance;
    HashMap<String, Book> bookDatabase;
    long booksAvailable;
    long booksIssued;
    long bookOnHoldOrReserved;
    public BookStorage() {
        // Initialize the book database
        // This could be a HashMap or any other data structure suitable for storing book records.
        this.bookDatabase = new HashMap<>();
        this.booksAvailable = 0;
        this.booksIssued = 0;
        this.bookOnHoldOrReserved = 0;
    }

    public static BookStorage getInstance() {
        if (instance == null) {
            instance = new BookStorage();
        }
        return instance;
    }
    // Method to add a new book
    public void addBook(Book book) {
        if (book != null && book.getIsbn() != null) {
            bookDatabase.put(book.getIsbn(), book);
            book.setStatus(BookStatus.AVAILABLE);
            booksAvailable++;
        } else {
            throw new IllegalArgumentException("Book or ISBN cannot be null");
        }
    }
    // Method to update an existing book's details
    public void updateBook(Book book) {
        if (book != null && book.getIsbn() != null) {
            if (bookDatabase.containsKey(book.getIsbn())) {
                BookStatus currentStatus = bookDatabase.get(book.getIsbn()).getStatus();
                BookStatus newStatus = book.getStatus();
                this.mapBookStatusCounters(currentStatus, newStatus);
                bookDatabase.put(book.getIsbn(), book);
            } else {
                throw new IllegalArgumentException("Book does not exist");
            }
        } else {
            throw new IllegalArgumentException("Book or ISBN cannot be null");
        }
    }

    public void mapBookStatusCounters(BookStatus currentStatus, BookStatus newStatus) {
        if (currentStatus != newStatus) {
            switch(currentStatus) {
                case AVAILABLE:
                    booksAvailable--;
                    break;
                case CHECKED_OUT:
                case RESERVED:
                    booksIssued--;
                    break;
                case BORROWED:
                case ON_HOLD:
                    bookOnHoldOrReserved--;
                    // No action needed for other statuses
            }
            switch(newStatus) {
                case AVAILABLE:
                    booksAvailable++;
                    break;
                case CHECKED_OUT:
                case RESERVED:
                    booksIssued++;
                    break;
                case BORROWED:
                case ON_HOLD:
                    bookOnHoldOrReserved++;
                    // No action needed for other statuses
            }
        }
    }
    // Method to delete a book
    public void deleteBook(String isbn) {
        if (isbn != null && bookDatabase.containsKey(isbn)) {
            Book bookDeleted = bookDatabase.remove(isbn);
            switch(bookDeleted.getStatus()) {
                case CHECKED_OUT:
                case RESERVED:
                case BORROWED:
                    booksIssued--;
                    break;
                default:
                    booksAvailable--;
            }
        } else {
            throw new IllegalArgumentException("ISBN cannot be null or does not exist");
        }
    }
    // Method to retrieve a book's details
    public Book getBookByISBN(String isbn) {
        if (isbn == null) {
            throw new IllegalArgumentException("ISBN cannot be null");
        } else if (!bookDatabase.containsKey(isbn)) {
            throw new IllegalArgumentException("Book does not exist");
        } else {
            return bookDatabase.get(isbn);
        }
    }

    public Book getBookByTitle(String title) {
        if (title == null) {
            throw new IllegalArgumentException("Title cannot be null");
        } else {
            for (Book book : bookDatabase.values()) {
                if (book.getTitle().equalsIgnoreCase(title)) {
                    return book;
                }
            }
            throw new IllegalArgumentException("Book with title " + title + " does not exist");
        }
    }

    public long getBooksAvailable() {
        return booksAvailable;
    }
    public long getBooksIssued() {
        return booksIssued;
    }
    public long getBooksOnHoldOrReserved() {
        return bookOnHoldOrReserved;
    }
}
