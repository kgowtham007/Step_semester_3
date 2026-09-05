package week4_constructors.class_problems;

import java.util.HashSet;
import java.util.Set;

public class BusTicket {
    private String passengerName;
    private String destination;
    private boolean checkedIn;

    public BusTicket(String passengerName, String destination) {
        if (passengerName == null || passengerName.trim().isEmpty() || !passengerName.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException("Invalid passenger name");
        }
        if (destination == null || destination.trim().isEmpty() || !destination.matches("[a-zA-Z ]+")) {
            throw new IllegalArgumentException("Invalid destination");
        }
        this.passengerName = passengerName.trim();
        this.destination = destination.trim();
        this.checkedIn = false;
    }

    public void markCheckedIn() {
        if (this.checkedIn) {
            System.out.println("Warning: Already checked in!");
        } else {
            this.checkedIn = true;
            System.out.println("Successfully checked in.");
        }
    }

    public static void processBatch(String[][] rawBookings) {
        int valid = 0, rejected = 0, duplicates = 0;
        Set<String> seen = new HashSet<>();

        for (String[] booking : rawBookings) {
            if (booking == null || booking.length < 2) {
                rejected++;
                continue;
            }
            try {
                BusTicket ticket = new BusTicket(booking[0], booking[1]);
                String pair = ticket.passengerName.toLowerCase() + "|" + ticket.destination.toLowerCase();
                if (seen.contains(pair)) {
                    duplicates++;
                } else {
                    seen.add(pair);
                    valid++;
                }
            } catch (IllegalArgumentException e) {
                rejected++;
            }
        }
        System.out.printf("Valid: %d | Rejected: %d | Duplicates skipped: %d\n", valid, rejected, duplicates);
    }
}