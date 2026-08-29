package week3_oop.class_problems;

class StudentRecord {
    String name;
    String regNo;
    HostelFeeAccount feeAccount;
    HostelRoom room;
    static int totalStudents = 0;

    StudentRecord(String name, String regNo, HostelFeeAccount feeAccount, HostelRoom room) {
        this.name = name;
        this.regNo = regNo;
        this.feeAccount = feeAccount;
        this.room = room;
        totalStudents++;
    }

    String fullStatus() {
        String roomStr = (room != null) ? room.roomNo : "unallotted";
        return name + " | Due: Rs " + feeAccount.getDue() + " | Room: " + roomStr;
    }
}

public class CampusMiniSystem {
    public static void main(String[] args) {
        HostelRoom r1 = new HostelRoom("C-214", 3, 2);
        HostelRoom r2 = new HostelRoom("C-507", 2, 1);

        StudentRecord s1 = new StudentRecord("Ravi", "R1", new HostelFeeAccount("R1", 200000, 60000), r1);
        StudentRecord s2 = new StudentRecord("Anitha", "R2", new HostelFeeAccount("R2", 180000, 0), r2);
        StudentRecord s3 = new StudentRecord("Karthik", "R3", new HostelFeeAccount("R3", 200000, 0), null);

        s1.feeAccount.pay(-5000); // Invalid payment rejected silently
        
        System.out.println(s1.fullStatus());
        System.out.println(s2.fullStatus());
        System.out.println(s3.fullStatus());
        System.out.println("Total students: " + StudentRecord.totalStudents);
    }
}