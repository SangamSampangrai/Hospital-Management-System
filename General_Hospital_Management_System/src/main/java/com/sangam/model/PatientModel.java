package com.sangam.model;

/**
 * User model class representing a user in the system.
 * This class follows the JavaBean standard with private fields and public getters/setters.
 */
public class PatientModel {
    private int id;
    private String firstname;
    private String lastname;
    private String password;
    private String gmail;

    public PatientModel() {}

    public PatientModel(String gmail, String password, String firstname, String lastname) {
        this.gmail = gmail;
        this.password = password;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getGmail() { return gmail; }
    public void setGmail(String gmail) { this.gmail = gmail; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFirstName() { return firstname; }
    public void setFirstName(String firstname) { this.firstname = firstname; }
    
    public String getLastName() {return lastname;}
    public void setLastName(String lastname) {this.lastname = lastname ;}
}
