package string.class_problems;

public class VipCustomerCheck {
    public static String validateCustomerId(String customerId) {
        if (customerId != null && customerId.startsWith("VIP-")) {
            return "VIP Customer";
        }
        return "Regular Customer";
    }

    public static void main(String[] args) {
        System.out.println(validateCustomerId("VIP-4589"));
        System.out.println(validateCustomerId("CUS-4589"));
    }
}