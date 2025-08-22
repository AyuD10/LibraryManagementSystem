package org.library.entity;

import java.util.HashSet;

public class Author {
    private String name;
    private String authorId;
    private String email;
    private HashSet<Book> booksWritten;

    public Author(String name, String authorId, String email) {
        this.name = name;
        this.authorId = authorId;
        this.email = email;
        this.booksWritten = new HashSet<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(String authorId) {
        this.authorId = authorId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public HashSet<Book> getBooksWritten() {
        return booksWritten;
    }
    public void setBooksWritten(HashSet<Book> booksWritten) {
        this.booksWritten = booksWritten;
    }
}
