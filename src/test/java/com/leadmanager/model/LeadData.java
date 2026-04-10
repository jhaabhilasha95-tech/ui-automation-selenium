package com.leadmanager.model;

public class LeadData {

    public final String firstName;
    public final String lastName;
    public final String email;
    public final String phone;
    public final String company;
    public final String status;

    public LeadData(String firstName, String lastName, String email,
                    String phone, String company, String status) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.phone     = phone;
        this.company   = company;
        this.status    = status;
    }

    public String fullName() {
        return firstName + " " + lastName;
    }
}
