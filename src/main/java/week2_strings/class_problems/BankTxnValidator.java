package week2_strings.class_problems;

public class BankTxnValidator {
    public static String normalizeReference(String raw) {
        if (raw == null) return "";
        String trimmed = raw.trim();
        if (trimmed.length() < 3) return trimmed;
        return trimmed.substring(0, 3).toUpperCase() + trimmed.substring(3);
    }

    public static String validateAndFormat(String raw) {
        String code = normalizeReference(raw);
        if (code.length() != 14) return "Invalid: wrong length";
        
        for (int i = 0; i < 3; i++) {
            if (!Character.isLetter(code.charAt(i))) return "Invalid: bank code must be 3 letters";
        }
        for (int i = 3; i < 14; i++) {
            if (!Character.isDigit(code.charAt(i))) return "Invalid: non-digit body";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("[").append(code.substring(0, 3)).append("] ")
          .append("DATE: ").append(code, 3, 5).append("/").append(code, 5, 7).append("/").append(code, 7, 9)
          .append(" | SEQ: ").append(code.substring(9));
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(validateAndFormat("hdf03022600042"));
        System.out.println(validateAndFormat("12F03022600042"));
    }
}