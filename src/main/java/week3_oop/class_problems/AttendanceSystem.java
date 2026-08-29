package week3_oop.class_problems;

class SrmStudent {
    String name;
    String regNo;
    int attendance;

    SrmStudent(String name, String regNo, int attendance) {
        this.name = name;
        this.regNo = regNo;
        this.attendance = attendance;
    }

    void addAttendanceUpdate(int newAttendance) {
        this.attendance = newAttendance;
    }

    boolean isEligible() {
        return this.attendance >= 75;
    }

    // Justification: classAverage operates across the entire array of students, not a single instance state.
    static double classAverage(SrmStudent[] students) {
        double sum = 0;
        for (SrmStudent s : students) sum += s.attendance;
        return sum / students.length;
    }
}

public class AttendanceSystem {
    public static void main(String[] args) {
        SrmStudent[] students = {
            new SrmStudent("Ravi", "101", 82),
            new SrmStudent("Anitha", "102", 68),
            new SrmStudent("Karthik", "103", 91),
            new SrmStudent("Meera", "104", 74),
            new SrmStudent("Suresh", "105", 60)
        };

        for (SrmStudent s : students) {
            System.out.println(s.name + " " + s.attendance + "% " + (s.isEligible() ? "Eligible" : "Detained"));
        }
        System.out.println("Class average: " + SrmStudent.classAverage(students) + "%");
    }
}