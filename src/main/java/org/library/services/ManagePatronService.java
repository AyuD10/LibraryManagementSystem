package org.library.services;
import org.library.StorageDB.PatronStorage;
import org.library.entity.Patron;

import java.util.Map;

public class ManagePatronService {
    PatronStorage patronStorage; // This will hold patron records, where key is patronId and value is patron details.
    // This service will handle operations related to patrons such as adding, updating, and deleting patron records.


    ManagePatronService() {
        // Initialize the patron storage
        this.patronStorage = new PatronStorage();
    }
    // Method to add a new patron
    public void addPatron(String name, String patronId, String email) {
        // Implementation for adding a new patron
        Patron newPatron = new Patron(name, patronId, email);
        patronStorage.addPatron(newPatron);

    }

    // Method to update an existing patron's details
    public void updatePatron(String patronId, String name, String email) {
        // Implementation for updating patron details
        Patron existingPatron = patronStorage.getPatron(patronId);
    }

    // Method to delete a patron
    public void deletePatron(String patronId) {
        // Implementation for deleting a patron
    }

    // Method to retrieve a patron's details
    public void getPatronDetails(String patronId) {
        // Implementation for retrieving patron details
    }

}
