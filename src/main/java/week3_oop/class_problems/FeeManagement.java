package week3_oop.class_problems;

class FeeAccount {
    private String regNo;
    private double totalFee;
    private double amountPaid;

    public FeeAccount(String regNo, double totalFee, double amountPaid) {
        this.regNo = regNo;
        this.totalFee = totalFee;
        this.amountPaid = amountPaid;
    }

    public void pay(double amount) {
        if (amount > 0) this.amountPaid += amount;
    }

    public double getDue() {
        return totalFee - amountPaid;
    }
}

class HostelFeeAccount extends FeeAccount {
    public HostelFeeAccount(String regNo, double totalFee, double amountPaid) {
        super(regNo, totalFee, amountPaid);
    }
    public void payInTwoInstallments(double amount) {
        pay(amount);
    }
}

class ScholarshipFeeAccount extends FeeAccount {
    private double scholarshipPercent;

    public ScholarshipFeeAccount(String regNo, double totalFee, double amountPaid, double scholarshipPercent) {
        super(regNo, totalFee, amountPaid);
        this.scholarshipPercent = scholarshipPercent;
    }

    public double effectiveDue() {
        double baseDue = getDue();
        return baseDue - (baseDue * (scholarshipPercent / 100.0));
    }
}

public class FeeManagement {
    public static void main(String[] args) {
        FeeAccount plain = new FeeAccount("R1", 150000, 150000);
        HostelFeeAccount hostel = new HostelFeeAccount("R2", 200000, 60000);
        ScholarshipFeeAccount sch = new ScholarshipFeeAccount("R3", 180000, 0, 20);

        System.out.println("Plain account due: Rs " + plain.getDue());
        System.out.println("Hostel account due: Rs " + hostel.getDue());
        if (sch instanceof ScholarshipFeeAccount) {
            System.out.println("Scholarship account effective due: Rs " + sch.effectiveDue());
        }
    }
}