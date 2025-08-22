package org.library.services;

import org.library.StorageDB.AuthorStorage;
import org.library.StorageDB.BookStorage;
import org.library.entity.Author;
import org.library.entity.Book;
import org.library.utility.BookStatus;

import java.util.List;

public class BookManagerService {
    BookStorage bookStorage; // This will hold book records, where key is ISBN and value is book details.
    AuthorStorage authorStorage; // This will hold author records, where key is authorId and value is author details.

    public BookManagerService() {
        // Initialize the book storage
        this.bookStorage = BookStorage.getInstance();
        this.authorStorage = AuthorStorage.getInstance();
    }

    // Method to add a new book
    public void addBook(String title, List<Author> authors, String isbn, int publishedYear) {
        // Implementation for adding a new book
        Book newBook = new Book(title, authors, isbn, publishedYear);
        bookStorage.addBook(newBook);
        authors.forEach((author) -> author.getBooksWritten().add(newBook));
    }

    // Method to update an existing book's details
    public void updateBook(Book newBook) {
        // Implementation for updating book details
        Book existingBook = bookStorage.getBookByISBN(newBook.getIsbn());
        if (existingBook != null) {
            this.refreshAuthorBookMapping(existingBook, newBook.getAuthors());
            //update done basis isbn of the books
            bookStorage.updateBook(newBook);
        } else {
            throw new IllegalArgumentException("Book with ISBN " + newBook.getIsbn() + " does not exist.");
        }
    }


    private void refreshAuthorBookMapping(Book existingBook, List<Author> newAuthors) {
        List<Author> existingAuthors = existingBook.getAuthors();

        // Remove the book written tage from authors who are no longer associated with it
        for (Author author : existingAuthors) {
            Author a = this.authorStorage.getAuthorByName(author.getName());
            author.getBooksWritten().remove(existingBook);
        }

        // Add the book to new authors
        for (Author author : newAuthors) {
            Author a = this.authorStorage.getAuthorByName(author.getName());
            if (a == null) {
                this.authorStorage.addAuthor(author);
            }
            author.getBooksWritten().remove(existingBook);

        }
        // Update the book's author list
        existingBook.setAuthors(newAuthors);
    }

    // Method to delete a book
    public void deleteBook(String isbn) {
        // Implementation for deleting a book
        Book existingBook = bookStorage.getBookByISBN(isbn);
        if (existingBook != null) {
            // Remove the book from authors' booksWritten list
            List<Author> authors = existingBook.getAuthors();
            for (Author author : authors) {
                Author a = this.authorStorage.getAuthorByName(author.getName());
                author.getBooksWritten().remove(existingBook);
            }
            bookStorage.deleteBook(isbn);
        } else {
            throw new IllegalArgumentException("Book with ISBN " + isbn + " does not exist.");
        }
    }

    // Method to retrieve a book's details
    public Book getBook(String isbn) {
        // Implementation for retrieving a book's details
        return bookStorage.getBookByISBN(isbn);
    }
}
