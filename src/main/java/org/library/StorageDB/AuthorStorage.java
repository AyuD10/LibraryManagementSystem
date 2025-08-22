package org.library.StorageDB;

import org.library.entity.Author;

import java.util.HashMap;

public class AuthorStorage {
    private static AuthorStorage instance;
    HashMap<String, Author> authorDatabase;
    public AuthorStorage() {
        // Initialize the author database
        // This could be a HashMap or any other data structure suitable for storing author records.
        this.authorDatabase = new HashMap<>();
    }

    public static AuthorStorage getInstance() {
        if (instance == null) {
            instance = new AuthorStorage();
        }
        return instance;
    }

    // Method to add a new author
    public void addAuthor(Author author) {
        if (author != null && author.getAuthorId() != null) {
            authorDatabase.put(author.getAuthorId(), author);
        } else {
            throw new IllegalArgumentException("Author or Author ID cannot be null");
        }
    }
    // Method to update an existing author's details
    public void updateAuthor(Author author) {
        if (author != null && author.getAuthorId() != null) {
            if (authorDatabase.containsKey(author.getAuthorId())) {
                authorDatabase.put(author.getAuthorId(), author);
            } else {
                throw new IllegalArgumentException("Author does not exist");
            }
        } else {
            throw new IllegalArgumentException("Author or Author ID cannot be null");
        }
    }
    // Method to delete an author
    public void deleteAuthor(String authorId) {
        if (authorId != null && authorDatabase.containsKey(authorId)) {
            authorDatabase.remove(authorId);
        } else {
            throw new IllegalArgumentException("Author ID cannot be null or does not exist");
        }
    }
    // Method to retrieve an author's details
    public Author getAuthorByName(String authorName) {
        if (authorName == null) {
            throw new IllegalArgumentException("Author ID cannot be null");
        } else if (!authorDatabase.containsKey(authorName)) {
            throw new IllegalArgumentException("Author does not exist");
        } else {
            return authorDatabase.get(authorName);
        }
    }
}
