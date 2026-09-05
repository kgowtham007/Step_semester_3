package week4_constructors.class_problems;

public class BusTicketAccount {
    protected String bookingId;
    protected double ticketFare;

    static {
        System.out.println("Initializing BusTicketAccount subsystem...");
    }

    public BusTicketAccount(String bookingId, double ticketFare) {
        this.bookingId = bookingId;
        this.ticketFare = ticketFare;
    }

    public BusTicketAccount(String bookingId) {
        this(bookingId, 1000.0);
    }

    public final double calculatePenalty(int minutesLate) {
        BoardingPenaltyCalculator calc = new BoardingPenaltyCalculator(1.0);
        return calc.calculatePenalty(this.ticketFare, minutesLate);
    }

    public static void processBatch(BusTicketAccount[] accounts, double[] amounts, int[] minutesLateArray) {
        int processed = 0, nulls = 0, sleeper = 0, regular = 0;
        double totalPenalties = 0.0;

        for (int i = 0; i < accounts.length; i++) {
            BusTicketAccount acc = accounts[i];
            if (acc == null) {
                nulls++;
                continue;
            }
            processed++;
            if (acc instanceof SleeperAccount) sleeper++;
            else regular++;

            totalPenalties += acc.calculatePenalty(minutesLateArray[i]);
        }
        System.out.printf("%d processed | %d null skipped | %d sleeper | %d regular | grand total penalties = %.1f\n",
                processed, nulls, sleeper, regular, totalPenalties);
    }
}

class SleeperAccount extends BusTicketAccount {
    public SleeperAccount(String bookingId, double ticketFare) {
        super(bookingId, ticketFare);
    }
}