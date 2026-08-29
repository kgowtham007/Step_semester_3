package week3_oop.class_problems;

class FixedStudent {
    String name;
    String regNo;
    int attendance;
    static String university = "SRM";
    static int admissionCount = 0;

    FixedStudent(String name, int attendance) {
        admissionCount++;
        this.name = name;
        this.attendance = attendance;
        this.regNo = "RA2311003010" + (10 + admissionCount);
    }

    void printIdCard() {
        System.out.println(name + " | " + regNo);
    }

    static void printTotalAdmissions() {
        System.out.println("Students admitted so far: " + admissionCount);
    }
}

public class StaticBoundaryDemo {
    public static void main(String[] args) {
        FixedStudent s1 = new FixedStudent("Ravi", 85);
        FixedStudent s2 = new FixedStudent("Meera", 90);

        s1.printIdCard();
        s2.printIdCard();
        FixedStudent.printTotalAdmissions();
    }
}