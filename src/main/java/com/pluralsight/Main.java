package com.pluralsight;

import java.util.ArrayList;

public class Main {
    static void main(){
        ArrayList<Asset> assets = new ArrayList<>();
        assets.add(new House("My Primary Residence", "Nov 2024", 750000, "123 Main St, Alexandria, VA", 1, 4500, 10000));
        assets.add(new House("My Vacation Home", "June 2020", 400000, "456 Beach Rd, Miami, FL", 3, 2000, 5000));

        assets.add(new Vehicle("My Daily Driver", "Feb 2026", 40000, "Mazda3", 2023, 50000));
        assets.add(new Vehicle("Tom's Truck", "Jan 2015", 35000, "Ford F-150", 2015, 120000));
        for(Asset a : assets){
        String message = "";
            if (a instanceof House) {
                House house = (House) a;
                message = "House at " + house.getAddress();
            } else if (a instanceof Vehicle) {
                Vehicle vehicle = (Vehicle) a;
                message = "Vehicle: " + vehicle.getYear() + " " + vehicle.getMakeModel();
            }
            System.out.println("--- Asset Info ---");
            System.out.println(message);
            System.out.println("Description:   " + a.getDescription());
            System.out.println("Date Acquired: " + a.getDateAcquired());
            System.out.printf("Original Cost: $%.2f\n", a.getOriginalCost());
            System.out.printf("Current Value: $%.2f\n", a.getValue());

        }

    }
}
