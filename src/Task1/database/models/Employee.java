package Task1.database.models;

import Task1.database.enums.Gender;

import javax.swing.text.Position;

public class Employee {
    private Long ID;
    private String fullName;
    private String email;
    private String phoneNumber;
    private double expirence;
    private Position position;
    private Gender gender;

    public Employee() {
    }

    public Employee(Long ID, String fullName, String email, String phoneNumber, double expirence, Position position, Gender gender) {
        this.ID = ID;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.expirence = expirence;
        this.position = position;
        this.gender = gender;
    }

    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getExpirence() {
        return expirence;
    }

    public void setExpirence(double expirence) {
        this.expirence = expirence;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Task1.database.models.Employee{" +
                "ID=" + ID +
                ", fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", expirence=" + expirence +
                ", position=" + position +
                ", gender=" + gender +
                '}';
    }
}
