package week4_constructors.assignment_problems;

public class FoodOrder {
    private String studentName;
    private String dishName;
    private boolean delivered;

    public FoodOrder(String studentName, String dishName) {
        if (studentName == null || studentName.trim().isEmpty() || dishName == null || dishName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid order details");
        }
        this.studentName = studentName.trim();
        this.dishName = dishName.trim();
        this.delivered = false;
    }

    public void markDelivered() {
        if (this.delivered) {
            System.out.println("Warning: Order double-served!");
        } else {
            this.delivered = true;
            System.out.println("Order marked as delivered.");
        }
    }

    public static void processBatch(String[][] rawOrders) {
        int valid = 0, rejected = 0;
        for (String[] order : rawOrders) {
            try {
                new FoodOrder(order[0], order[1]);
                valid++;
            } catch (Exception e) {
                rejected++;
            }
        }
        System.out.printf("Valid: %d | Rejected: %d\n", valid, rejected);
    }
}