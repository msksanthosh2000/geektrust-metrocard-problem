package com.example.geektrust.model;

import java.util.*;

public class MetroStation {
    String name;
    double totalCollection = 0;
    double totalDiscount = 0;
    Map<String, Integer> passengerCount = new HashMap<>();

    public MetroStation(String name) {
        this.name = name;
        passengerCount.put("ADULT", 0);
        passengerCount.put("KID", 0);
        passengerCount.put("SENIOR_CITIZEN", 0);
    }

    public void addCollection(double amount, double discount) {
        totalCollection += amount;
        totalDiscount += discount;
    }

    public void addPassenger(String type) {
        passengerCount.put(type, passengerCount.get(type) + 1);
    }

    public void printSummary() {
        System.out.println("TOTAL_COLLECTION " + name + " " + (int) totalCollection + " " + (int) totalDiscount);
        System.out.println("PASSENGER_TYPE_SUMMARY");
        // sort by passenger count in desc or if same count do by Type of passenger in asc
        List<Map.Entry<String, Integer>> list = new ArrayList<>(passengerCount.entrySet());

        Collections.sort(list, (a, b) -> {
            int cmp = b.getValue().compareTo(a.getValue());
            if (cmp == 0) {
                return a.getKey().compareTo(b.getKey());
            }
            return cmp;
        });

        for (Map.Entry<String, Integer> entry : list) {
            if(entry.getValue() == 0 || entry.getValue() < 0) continue;
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

    }

    public double getTotalCollection() {
        return totalCollection;
    }

    public double getTotalDiscount() {
        return totalDiscount;
    }

    public int getPassengerCount(String type) {
        return passengerCount.getOrDefault(type, 0);
    }
}
