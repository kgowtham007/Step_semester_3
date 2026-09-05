package week4_constructors.class_problems;

public final class BoardingPenaltyCalculator {
    private final double minimumPenaltyPercent;

    public BoardingPenaltyCalculator(double minimumPenaltyPercent) {
        this.minimumPenaltyPercent = minimumPenaltyPercent;
    }

    public final double calculatePenalty(double ticketFare, int minutesLate) {
        if (ticketFare < 0 || minutesLate < 0) {
            throw new IllegalArgumentException("Negative input not allowed");
        }
        if (minutesLate == 0) return 0.0;

        double tiered = 0.0;
        int m1 = Math.min(minutesLate, 5);
        tiered += m1 * (0.005 * ticketFare);

        if (minutesLate > 5) {
            int m2 = Math.min(minutesLate - 5, 10);
            tiered += m2 * (0.01 * ticketFare);
        }
        if (minutesLate > 15) {
            int m3 = minutesLate - 15;
            tiered += m3 * (0.02 * ticketFare);
        }

        double floor = (minimumPenaltyPercent / 100.0) * ticketFare;
        return Math.max(tiered, floor);
    }
}