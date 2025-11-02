package com.example.geektrust;

import com.example.geektrust.domain.MetroCard;
import com.example.geektrust.model.MetroStation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static junit.framework.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {
    @BeforeEach
    void setup() {
        Main.cards.clear();
        Main.stations.clear();
        Main.lastStation.clear();
        Main.fareByType.clear();

        Main.stations.put("CENTRAL", new MetroStation("CENTRAL"));
        Main.stations.put("AIRPORT", new MetroStation("AIRPORT"));
        Main.fareByType.put("ADULT", 200);
        Main.fareByType.put("SENIOR_CITIZEN", 100);
        Main.fareByType.put("KID", 50);
    }

    @Test
    void testCase1_SingleTrip() {
        Main.cards.put("METROCARD1", new MetroCard("METROCARD1", 600));

        Main.handleCheckIn("METROCARD1", "ADULT", "AIRPORT");

        // Assertions
        MetroCard card = Main.cards.get("METROCARD1");
        MetroStation airport = Main.stations.get("AIRPORT");

        assertEquals(400.0, card.balance, 0.01);
        assertEquals(200.0, airport.getTotalCollection(), 0.01);
    }

    @Test
    void testCase2_MultipleTripsAndDiscounts() {
        Main.cards.put("MC1", new MetroCard("MC1", 600));
        Main.cards.put("MC2", new MetroCard("MC2", 500));
        Main.cards.put("MC3", new MetroCard("MC3", 50));
        Main.cards.put("MC4", new MetroCard("MC4", 50));
        Main.cards.put("MC5", new MetroCard("MC5", 200));

        Main.handleCheckIn("MC1", "ADULT", "CENTRAL");
        Main.handleCheckIn("MC2", "SENIOR_CITIZEN", "CENTRAL");
        Main.handleCheckIn("MC1", "ADULT", "AIRPORT");
        Main.handleCheckIn("MC3", "KID", "AIRPORT");
        Main.handleCheckIn("MC4", "ADULT", "AIRPORT");
        Main.handleCheckIn("MC5", "KID", "AIRPORT");

        MetroStation central = Main.stations.get("CENTRAL");
        MetroStation airport = Main.stations.get("AIRPORT");

        assertTrue(central.getTotalCollection() >= 300, "CENTRAL should have collected at least 300");
        assertTrue(airport.getTotalCollection() >= 400, "AIRPORT should have collected at least 400");
    }

    @Test
    void testRechargeAndServiceFee() {
        Main.cards.clear();
        Main.stations.clear();
        Main.lastStation.clear();
        Main.fareByType.clear();

        Main.cards.put("MC2", new MetroCard("MC2", 50));
        Main.stations.put("CENTRAL", new MetroStation("CENTRAL"));
        Main.fareByType.put("ADULT", 200);

        Main.handleCheckIn("MC2", "ADULT", "CENTRAL");

        MetroCard card = Main.cards.get("MC2");
        MetroStation central = Main.stations.get("CENTRAL");

        assertEquals(0.0, card.balance, 0.01);
        assertTrue(central.getTotalCollection() > 200);
    }
}