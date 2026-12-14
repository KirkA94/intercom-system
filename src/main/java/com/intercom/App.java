
package com.intercom;
import java.util.HashMap;

import com.intercom.model.Resident;

public class App {

    public static void main(String[] args) {

        // Create three resident objects
        Resident res1 = new Resident(1, "John Smith", "2A", "7180000001");
        Resident res2 = new Resident(2, "Sarah Johnson", "3B", "7180000002");
        Resident res3 = new Resident(3, "Michael Brown", "4C", "7180000003");


        // Print all three residents
        System.out.println(res1.toString());
        System.out.println(res2.toString());
        System.out.println(res3.toString());

        // Print the second resident's apartment number
        System.out.println(res2.getAptNumber());

        HashMap<String, Resident> residents = new HashMap<>();

        residents.put(res1.getAptNumber(), res1);
        residents.put(res2.getAptNumber(), res2);
        residents.put(res3.getAptNumber(), res3);

        System.out.println(residents.get("3B"));
        System.out.println(residents.get("9Z"));
        System.out.println("total number of registered residents: " + residents.size());

    }
}
