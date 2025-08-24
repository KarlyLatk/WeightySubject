package org.example;

public class Converter {

    // Takes input from App class and converts it to pounds.
    // If there is only one pound, it will be singular else it will be plural
    public String toPounds(int i) {
        double lb = i/16.0;
        if (lb == 1.0){
            return String.format("%.4f lb", lb);
        }
        return String.format("%.4f lbs", lb);

    }

    // Does the same exact process as the code above, except separates pounds and ounces
    public String toPoundsAndOunces(int i) {
        int lb = i/16;
        int oz = i%16;

        if (lb == 1.0){
            return String.valueOf(lb) + " lb " + String.valueOf(oz) + " oz";
        }
        return String.valueOf(lb) + " lbs " + String.valueOf(oz) + " oz";

    }

}
