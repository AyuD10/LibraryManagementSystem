package org.library.entity;

import org.library.utility.BookStatus;

import java.util.List;

public class Book {
    String title;
    List<Author> authors;
    String isbn;
    int publishedYear;
    BookStatus status;

    public Book(String title, List<Author> authors, String isbn, int publishedYear) {
        this.title = title;
        this.authors = authors;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
        this.status = BookStatus.AVAILABLE; // Default status
    }

    public Book(String title, List<Author> authors, String isbn, int publishedYear, BookStatus status) {
        this.title = title;
        this.authors = authors;
        this.isbn = isbn;
        this.publishedYear = publishedYear;
        this.status = status; // Default status
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public List<Author> getAuthors() {
        return authors;
    }
    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public int getPublishedYear() {
        return publishedYear;
    }
    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }
    public BookStatus getStatus() {
        return status;
    }
    public void setStatus(BookStatus status) {
        this.status = status;
    }
}
