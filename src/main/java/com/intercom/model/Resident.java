
package com.intercom.model;

public class Resident {

    private int id;
    private String name;
    private String aptNumber;
    private String phoneNumber;
    private String directoryCode;


    public Resident(int id, String name, String aptNumber, String phoneNumber, String directoryCode) {
        this.id = id;
        this.name = name;
        this.aptNumber = aptNumber;
        this.phoneNumber = phoneNumber;
        this.directoryCode = directoryCode;
    }

    public int getId() {
        return id;
    }

    public String getDirectoryCode() {
        return directoryCode;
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
        return "Resident [id=" + id + ", name=" + name + ", aptNumber=" + aptNumber + ", Directory code=" + directoryCode +  "]";
    }

    
    
    

}


