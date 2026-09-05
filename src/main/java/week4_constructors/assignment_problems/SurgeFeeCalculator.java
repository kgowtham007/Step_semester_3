package week4_constructors.assignment_problems;

public final class SurgeFeeCalculator {
    private final double minimumSurgePercent;

    public SurgeFeeCalculator(double minimumSurgePercent) {
        this.minimumSurgePercent = minimumSurgePercent;
    }

    public final double calculateSurgeFee(double orderValue, int delayMinutes) {
        if (orderValue < 0 || delayMinutes < 0) {
            throw new IllegalArgumentException("Negative input not allowed");
        }
        if (delayMinutes == 0) return 0.0;

        double tiered = 0.0;
        int m1 = Math.min(delayMinutes, 5);
        tiered += m1 * (0.005 * orderValue);

        if (delayMinutes > 5) {
            int m2 = Math.min(delayMinutes - 5, 10);
            tiered += m2 * (0.01 * orderValue);
        }
        if (delayMinutes > 15) {
            int m3 = delayMinutes - 15;
            tiered += m3 * (0.02 * orderValue);
        }

        double floor = (minimumSurgePercent / 100.0) * orderValue;
        return Math.max(tiered, floor);
    }
}