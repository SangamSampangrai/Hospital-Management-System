package com.sangam.model;

public class DoctorModel {

    private int doctorId;
    private int userId;           // linked to users table
    private String fullName;
    private String specialization;
    private int deptId;           // FK → departments table
    private String deptName;      // joined from departments (read-only display)
    private String phone;
    private String email;
    private String status;        // "active" or "inactive"

    // Default constructor
    public DoctorModel() {}

    // Parameterized constructor
    public DoctorModel(String fullName, String specialization, int deptId, String phone) {
        this.fullName       = fullName;
        this.specialization = specialization;
        this.deptId         = deptId;
        this.phone          = phone;
    }

    // Getters and Setters
    public int getDoctorId()                 { return doctorId; }
    public void setDoctorId(int id)          { this.doctorId = id; }

    public int getUserId()                   { return userId; }
    public void setUserId(int userId)        { this.userId = userId; }

    public String getFullName()              { return fullName; }
    public void setFullName(String name)     { this.fullName = name; }

    public String getSpecialization()                        { return specialization; }
    public void setSpecialization(String specialization)     { this.specialization = specialization; }

    public int getDeptId()                   { return deptId; }
    public void setDeptId(int deptId)        { this.deptId = deptId; }

    public String getDeptName()              { return deptName; }
    public void setDeptName(String name)     { this.deptName = name; }

    public String getPhone()                 { return phone; }
    public void setPhone(String phone)       { this.phone = phone; }

    public String getEmail()                 { return email; }
    public void setEmail(String email)       { this.email = email; }

    public String getStatus()                { return status; }
    public void setStatus(String status)     { this.status = status; }

    @Override
    public String toString() {
        return "Doctor{id=" + doctorId +
               ", name=" + fullName +
               ", specialization=" + specialization +
               ", dept=" + deptName + "}";
    }
}