package week4_constructors.assignment_problems;

public class DeliveryAccount {
    protected String studentId;
    protected double orderValue;

    static {
        System.out.println("Initializing DeliveryAccount subsystem...");
    }

    public DeliveryAccount(String studentId, double orderValue) {
        this.studentId = studentId;
        this.orderValue = orderValue;
    }

    public DeliveryAccount(String studentId) {
        this(studentId, 100.0);
    }

    public final double calculateSurgeFee(int delayMinutes) {
        SurgeFeeCalculator calc = new SurgeFeeCalculator(1.0);
        return calc.calculateSurgeFee(this.orderValue, delayMinutes);
    }

    public static void processBatch(DeliveryAccount[] accounts, double[] amounts, int[] delayMinutesArray) {
        int processed = 0, nulls = 0, premium = 0, regular = 0;
        double totalSurge = 0.0;

        for (int i = 0; i < accounts.length; i++) {
            DeliveryAccount acc = accounts[i];
            if (acc == null) {
                nulls++;
                continue;
            }
            processed++;
            if (acc instanceof PremiumAccount) premium++;
            else regular++;

            totalSurge += acc.calculateSurgeFee(delayMinutesArray[i]);
        }
        System.out.printf("%d processed | %d null skipped | %d premium | %d regular | grand total surge fees = %.1f\n",
                processed, nulls, premium, regular, totalSurge);
    }
}

class PremiumAccount extends DeliveryAccount {
    public PremiumAccount(String studentId, double orderValue) {
        super(studentId, orderValue);
    }
}