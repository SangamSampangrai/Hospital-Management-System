package com.sangam.model;

import java.sql.Date;

public class PatientModel {

    private int patientId;
    private int userId;          // linked to users table (if self-login)
    private String fullName;
    private Date dob;
    private String gender;
    private String bloodGroup;
    private String phone;
    private String address;
    private int registeredBy;    // FK → users.user_id (receptionist or admin)
    private String createdAt;
    private String registeredByName;

    // Default constructor (required for DAO)
    public PatientModel() {}

    // Parameterized constructor (useful for quick object creation)
    public PatientModel(String fullName, String gender, String phone, String address) {
        this.fullName  = fullName;
        this.gender    = gender;
        this.phone     = phone;
        this.address   = address;
    }

    // Getters and Setters
    public int getPatientId()            { return patientId; }
    public void setPatientId(int id)     { this.patientId = id; }

    public int getUserId()               { return userId; }
    public void setUserId(int userId)    { this.userId = userId; }

    public String getFullName()          { return fullName; }
    public void setFullName(String name) { this.fullName = name; }

    public Date getDob()                 { return dob; }
    public void setDob(Date dob)         { this.dob = dob; }

    public String getGender()            { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBloodGroup()                  { return bloodGroup; }
    public void setBloodGroup(String bloodGroup)   { this.bloodGroup = bloodGroup; }

    public String getPhone()             { return phone; }
    public void setPhone(String phone)   { this.phone = phone; }

    public String getAddress()               { return address; }
    public void setAddress(String address)   { this.address = address; }

    public int getRegisteredBy()                 { return registeredBy; }
    public void setRegisteredBy(int uid)         { this.registeredBy = uid; }

    public String getCreatedAt()                 { return createdAt; }
    public void setCreatedAt(String createdAt)   { this.createdAt = createdAt; }
    
    public String getRegisteredByName()  		{return registeredByName;}

    public void setRegisteredByName(String rName) 	{this.registeredByName = rName;}

    // toString — useful for debugging in Eclipse console
    @Override
    public String toString() {
        return "Patient{id=" + patientId +
               ", name=" + fullName +
               ", gender=" + gender +
               ", phone=" + phone + "}";
    }
}