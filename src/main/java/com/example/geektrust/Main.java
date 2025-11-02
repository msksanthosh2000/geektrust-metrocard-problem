package com.example.geektrust;

import com.example.geektrust.domain.MetroCard;
import com.example.geektrust.model.MetroStation;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;


public class Main {

    static Map<String, MetroCard> cards = new HashMap<>();
    static Map<String, MetroStation> stations = new HashMap<>();
    static Map<String, String> lastStation = new HashMap<>();
    static Map<String, Integer> fareByType = new HashMap<>();


    public static void main(String[] args) {

        fareByType.put("KID", 50);
        fareByType.put("ADULT", 200);
        fareByType.put("SENIOR_CITIZEN", 100);
        try {
            FileInputStream fis = new FileInputStream(args[0]);
            Scanner sc = new Scanner(fis);

            stations.put("CENTRAL", new MetroStation("CENTRAL"));
            stations.put("AIRPORT", new MetroStation("AIRPORT"));

            while (sc.hasNextLine()) {

                String[] input = sc.nextLine().trim().split(" ");
                if (input.length == 0 || input[0].isEmpty()) continue;

                switch (input[0]) {
                    case "BALANCE":
                        // create new MetroCard with given balance
                        cards.put(input[1], new MetroCard(input[1], Double.parseDouble(input[2])));
                        break;

                    case "CHECK_IN":
                        // proccess passenger check-in and fare deduction
                        handleCheckIn(input[1], input[2], input[3]);
                        break;

                    case "PRINT_SUMMARY":
                        stations.get("CENTRAL").printSummary();
                        stations.get("AIRPORT").printSummary();
                        break;
                    default:
                        break;
                }
            }

            sc.close(); // Close file scanner
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void handleCheckIn(String cardId, String type, String fromStation) {
        MetroCard card = cards.get(cardId);
        MetroStation station = stations.get(fromStation);
        int fare = fareByType.get(type);
        double discount = 0;

        if (lastStation.containsKey(cardId) && !lastStation.get(cardId).equals(fromStation)) {
            discount = fare / 2.0;
            fare /= 2;
            lastStation.remove(cardId);
        } else {
            lastStation.put(cardId, fromStation);
        }

        if (card.balance < fare) {
            double rechargeAmount = fare - card.balance;
            double serviceFee = rechargeAmount * 0.02;
            card.recharge(rechargeAmount);
            station.addCollection(serviceFee, 0);
        }

        card.deduct(fare);
        station.addCollection(fare, discount);
        station.addPassenger(type);
    }

}

