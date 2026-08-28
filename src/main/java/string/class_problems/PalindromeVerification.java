package string.class_problems;

public class PalindromeVerification {
    public static boolean isPalindromeIterative(String text) {
        int left = 0, right = text.length() - 1;
        while (left < right) {
            if (text.charAt(left++) != text.charAt(right--)) return false;
        }
        return true;
    }

    public static boolean isPalindromeRecursive(String text) {
        if (text.length() <= 1) return true;
        if (text.charAt(0) != text.charAt(text.length() - 1)) return false;
        return isPalindromeRecursive(text.substring(1, text.length() - 1));
    }

    public static boolean isPalindromeArrayReversal(String text) {
        char[] original = text.toCharArray();
        char[] reversed = new char[original.length];
        for (int i = 0; i < original.length; i++) {
            reversed[i] = original[original.length - 1 - i];
        }
        return new String(original).equals(new String(reversed));
    }

    public static void main(String[] args) {
        String testStr = "madam";
        String res1 = isPalindromeIterative(testStr) ? "Palindrome" : "Not Palindrome";
        String res2 = isPalindromeRecursive(testStr) ? "Palindrome" : "Not Palindrome";
        String res3 = isPalindromeArrayReversal(testStr) ? "Palindrome" : "Not Palindrome";

        System.out.println("Iterative: " + res1 + " | Recursive: " + res2 + " | Array Reversal: " + res3);
    }
}