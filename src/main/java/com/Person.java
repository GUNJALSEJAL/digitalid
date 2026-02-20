package com;

import java.io.BufferedWriter;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Person {

    private String personID;
    private String firstName;
    private String lastName;
    private String address;
    private String birthDate;

    // Constructor
    public Person(String personID, String firstName, String lastName, String address, String birthDate) {
        this.personID = personID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.birthDate = birthDate;
    }

    // Getters
    public String getPersonID() {
        return personID;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getAddress() {
        return address;
    }

    public String getBirthDate() {
        return birthDate;
    }

    // validate person id
    public boolean isValidPersonID() {
        if (personID == null || personID.length() != 10) {
            return false;
        }

        // First two characters must be digits between 2 and 9
        if (!personID.substring(0,2).matches("[2-9]{2}")) {
            return false;
        }

        // last two characters must be uppercase letters
        if (!personID.substring(8,10).matches("[A-Z]{2}")) {
            return false;
        }

        // Characters 3 to 8 must contain at least 2 special characters
        String middlePart = personID.substring(2,8);

        int specialCount = 0;
        for (char ch : middlePart.toCharArray()) {
            if (!Character.isLetterOrDigit(ch)) {
                specialCount++;
            
            }
        }

        return specialCount >=2;
    }

    public boolean isValidAddress() {
        if (address == null) {
            return false;
        }

        String[] parts = address.split("\\|");

        if (parts.length != 5) {
            return false;
        }

        // Check state is Victoria
        if (!parts[3].equals("Victoria")) {
            return false;
        }

        return true;
    }
    
    public boolean isValidBirthDate() {
        return birthDate != null && birthDate.matches("\\d{2}-\\d{2}-\\d{4}");
    }
    // This method adds the person to person.txt if all validations pass
    public boolean addPerson() {
        // Check all conditions first
        if (!isValidPersonID() || !isValidAddress() || !isValidBirthDate()) {
            return false;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("persons.txt", true))) {

            // Store data in readable format
            writer.write(personID + "|" + firstName + "|" + lastName + "|" + address + "|" + birthDate);
            writer.newLine();

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
