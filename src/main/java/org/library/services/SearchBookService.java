package org.library.services;

import org.library.StorageDB.AuthorStorage;
import org.library.StorageDB.BookStorage;
import org.library.entity.Author;
import org.library.entity.Book;

import java.util.ArrayList;
import java.util.List;

public class SearchBookService {
    private final BookStorage bookStorage;
    private final AuthorStorage authorStorage;

    public SearchBookService() {
        this.bookStorage = BookStorage.getInstance();
        this.authorStorage = AuthorStorage.getInstance();
    }

    public List<Book> searchByISBN(String isbn) {
        Book book = bookStorage.getBookByISBN(isbn);
        return book != null ? List.of(book) : List.of();
    }

    public List<Book> searchByTitle(String title) {
        Book book = bookStorage.getBookByTitle(title);
        return book != null ? List.of(book) : List.of();
    }

    public List<Book> searchByAuthor(String authorName) {
        Author author = authorStorage.getAuthorByName(authorName);
        List<Book> booksWritten = new ArrayList<>(List.of());
        for(Book bookWritten : author.getBooksWritten()) {
            Book book = bookStorage.getBookByISBN(bookWritten.getIsbn());
            booksWritten.add(book);
        }
        return booksWritten;
    }
}
