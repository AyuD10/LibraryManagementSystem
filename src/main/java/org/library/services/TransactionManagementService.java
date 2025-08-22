package org.library.services;

import org.library.StorageDB.BookStorage;
import org.library.StorageDB.PatronStorage;
import org.library.entity.Book;
import org.library.entity.BookTransaction;
import org.library.entity.Patron;
import org.library.utility.BookStatus;

import java.util.Calendar;
import java.util.Date;

public class TransactionManagementService {
    private final BookStorage bookStorage;
    private final PatronStorage patronStorage;

    public TransactionManagementService() {
        this.bookStorage = BookStorage.getInstance();
        this.patronStorage = PatronStorage.getInstance();
    }

    public long getBooksAvailable() {
        return bookStorage.getBooksAvailable();
    }

    public long getBooksIssued() {
        return bookStorage.getBooksIssued();
    }

    public long getBookOnHolderReserved() {
        return bookStorage.getBooksOnHoldOrReserved();
    }

    public long getTotalPatrons() {
        return patronStorage.patronCount();
    }

    public void reserveBook(String isbn, String patronId) {
        // Implementation for reserving a book for a patron
        Patron patron = patronStorage.getPatron(patronId);
        Book book = bookStorage.getBookByISBN(isbn);
        book.setStatus(BookStatus.RESERVED);

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.DAY_OF_YEAR, 30);
        Date returnDate = calendar.getTime();

        BookTransaction transaction = new BookTransaction(book, patron, new Date(), returnDate);
    }

    public void borrowBook(String isbn, String patronId) {
        // Implementation for reserving a book for a patron
        Patron patron = patronStorage.getPatron(patronId);
        Book book = bookStorage.getBookByISBN(isbn);
        book.setStatus(BookStatus.BORROWED);

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(Calendar.DAY_OF_YEAR, 7);
        Date scheduledReturnDate = calendar.getTime();

        BookTransaction transaction = new BookTransaction(book, patron, new Date(), scheduledReturnDate);
    }

    public void returnBook(String isbn, String patronId) {
        // Implementation for reserving a book for a patron
        Book book = bookStorage.getBookByISBN(isbn);
        bookStorage.mapBookStatusCounters(book.getStatus(), BookStatus.AVAILABLE);
        book.setStatus(BookStatus.AVAILABLE);


        Patron patron = patronStorage.getPatron(patronId);
        for(BookTransaction bt : patron.getTransactionHistory()) {
            if(bt.getBook().getIsbn().equals(isbn) && bt.getReturnDate() == null) {
                bt.setReturnDate(new Date());
                return;
            }
        }
    }


}
