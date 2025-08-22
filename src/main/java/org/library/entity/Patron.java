package org.library.entity;

import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String name;
    private String patronId;
    private String email;
    private List<BookTransaction> transactionHistory;

    public Patron(String name, String patronId, String email) {
        this.name = name;
        this.patronId = patronId;
        this.email = email;
        this.transactionHistory = new ArrayList<BookTransaction>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPatronId() {
        return patronId;
    }
    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public List<BookTransaction> getTransactionHistory() {
        return transactionHistory;
    }
    public void setTransactionHistory(List<BookTransaction> transactionHistory) {
        this.transactionHistory = transactionHistory;
    }
}
