package org.library.StorageDB;

import org.library.entity.Patron;

import java.util.Map;

public class PatronStorage {
    private static PatronStorage instance;
    Map<String, Patron> patronDatabase;

    public PatronStorage() {
        // Initialize the patron database
        // This could be a HashMap or any other data structure suitable for storing patron records.
        this.patronDatabase = new java.util.HashMap<>();
    }

    public static PatronStorage getInstance() {
        if (instance == null) {
            instance = new PatronStorage();
        }
        return instance;
    }

    // Method to add a new patron
    public void addPatron(Patron patron) {
        if (patron != null && patron.getPatronId() != null) {
            patronDatabase.put(patron.getPatronId(), patron);
        } else {
            throw new IllegalArgumentException("Patron or Patron ID cannot be null");
        }
    }

    // Method to update an existing patron's details
    public void updatePatron(Patron patron) {
        if (patron != null && patron.getPatronId() != null) {
            if (patronDatabase.containsKey(patron.getPatronId())) {
                patronDatabase.put(patron.getPatronId(), patron);
            } else {
                throw new IllegalArgumentException("Patron does not exist");
            }
        } else {
            throw new IllegalArgumentException("Patron or Patron ID cannot be null");
        }
    }
    // Method to delete a patron
    public void deletePatron(String patronId) {
        if (patronId != null && patronDatabase.containsKey(patronId)) {
            patronDatabase.remove(patronId);
        } else {
            throw new IllegalArgumentException("Patron ID cannot be null or does not exist");
        }
    }

    // Method to retrieve a patron's details
    public Patron getPatron(String patronId) {
        if (patronId == null) {
            throw new IllegalArgumentException("Patron ID cannot be null");
        } else if (!patronDatabase.containsKey(patronId)) {
            throw new IllegalArgumentException("Patron does not exist");
        } else {
            return patronDatabase.get(patronId);
        }
    }

    public int patronCount() {
        return this.patronDatabase.size();
    }

}
