package com.intercom;

import java.util.HashMap;
import java.util.Scanner;
import com.intercom.model.Resident;

public class App {

    public static void main(String[] args) {

        Resident res1 = new Resident(1, "John Smith", "2A", "7180000001");
        Resident res2 = new Resident(2, "Sarah Johnson", "3B", "7180000002");
        Resident res3 = new Resident(3, "Michael Brown", "4C", "7180000003");

        HashMap<String, Resident> residents = new HashMap<>();

        residents.put(res1.getAptNumber(), res1);
        residents.put(res2.getAptNumber(), res2);
        residents.put(res3.getAptNumber(), res3);

      
// 1. Create a Scanner object
        Scanner scnr = new Scanner(System.in);

// 2. Print a welcome message
        System.out.println("Welcome to AustinApartments !");

// 3. Ask the visitor to enter an apartment number
        System.out.println("Enter an Apt Number");

// 4. Store the input in a String called aptSearch
        String aptSearch = scnr.nextLine();
// 5. Check if the apartment exists using containsKey()
        if(residents.containsKey(aptSearch)){

        
// 6. If it exists, display the resident
System.out.println(residents.get(aptSearch));
        }else{
// 7. Otherwise, display "Apartment not found."
    System.out.println("Apartment not found.");
        }
// 8. Close the Scanner
        scnr.close();

    
    }
}