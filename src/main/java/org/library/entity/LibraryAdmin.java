package org.library.entity;


public class LibraryAdmin extends Patron {
    String adminId;

    public LibraryAdmin(String name, String patronId, String email, String adminId) {
        super(name, patronId, email);
        this.adminId = adminId;
    }

    // Getters and Setters
    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }
}
