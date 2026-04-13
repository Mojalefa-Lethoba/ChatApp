package com.globalconnectchats;

public class User {

    private final String firstName;
    private final String lastName;
    private final String username;
    private final String password;
    private final String phoneNumber;
    public User(String firstName, String lastName, String username, String password, String phoneNumber) {
        this.firstName = firstName; this.lastName = lastName; this.username = username;
        this.password = password; this.phoneNumber = phoneNumber;
    }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getUsername()  { return username; }
    public String getPassword()  { return password; }
    public String getPhoneNumber() { return phoneNumber; }
}