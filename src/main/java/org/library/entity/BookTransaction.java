package org.library.entity;

import java.util.Date;

public class BookTransaction {
    Book book;
    Patron patron;
    Date borrowDate;
    Date scheduledReturnDate;
    Date returnDate; //actual return date

    public BookTransaction(Book book, Patron patron, Date borrowDate, Date scheduledReturnDate) {
        this.book = book;
        this.patron = patron;
        this.borrowDate = borrowDate;
        this.scheduledReturnDate = scheduledReturnDate;
    }

    // Getters and Setters
    public Book getBook() {
        return book;
    }
    public void setBook(Book book) {
        this.book = book;
    }
    public Patron getPatron() {
        return patron;
    }
    public void setPatron(Patron patron) {
        this.patron = patron;
    }
    public Date getTransactionDate() {
        return borrowDate;
    }
    public void setTransactionDate(Date transactionDate) {
        this.borrowDate = transactionDate;
    }
    public Date getScheduledReturnDate() {
        return scheduledReturnDate;
    }
    public void setScheduledReturnDate(Date scheduledReturnDate) {
        this.scheduledReturnDate = scheduledReturnDate;
    }
    public Date getReturnDate() {
        return returnDate;
    }
    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
}
