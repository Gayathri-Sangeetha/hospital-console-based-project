package model;

public class Doctor {
    private String name;
    private int age;
    private String gender;
    private String specialization;
    private String contact;

    // Constructor
    public Doctor(String name, int age, String gender, String specialization, String contact) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.specialization = specialization;
        this.contact = contact;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
