
package com.intercom.model;

public class Resident {

    private int id;
    private String name;
    private String aptNumber;
    private String phoneNumber;

    public Resident(int id, String name, String aptNumber, String phoneNumber) {
        this.id = id;
        this.name = name;
        this.aptNumber = aptNumber;
        this.phoneNumber = phoneNumber;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAptNumber() {
        return aptNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "Resident [id=" + id + ", name=" + name + ", aptNumber=" + aptNumber + "]";
    }

    
    
    

}


