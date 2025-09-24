package LMSTask.models;

import LMSTask.service.Genders;
import Task1.database.enums.Gender;

public class Reader {
    private Long id;
    private String fullName;
    private String email;
    private int phoneNumber;
    private Genders gender;


    public Reader() {

    }

    public Reader(Long id, String fullName, String email, int phoneNumber, Genders gender) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Genders getGender() {
        return gender;
    }

    public void setGender(Genders gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Reader(" +
                "Id: " + id +
                ", Full Name: '" + fullName + '\'' +
                ", E-mail: '" + email + '\'' +
                ", Phone Number: '" + phoneNumber + '\'' +
                ", Gender: " + gender +
                ')';
    }

}
