package week3_oop.assigment_problems;

class CompanyEmployeeRecord {
    String name;
    String empId;
    Employee employee;
    ParkingSlot slot;
    static int totalRecords = 0;

    CompanyEmployeeRecord(String name, String empId, Employee employee, ParkingSlot slot) {
        this.name = name;
        this.empId = empId;
        this.employee = employee;
        this.slot = slot;
        totalRecords++;
    }

    String fullProfile() {
        double pay = (employee instanceof ManagerEmployee) ? ((ManagerEmployee) employee).effectiveSalary() : employee.getSalary();
        String slotStr = (slot != null) ? slot.slotNo : "no parking assigned";
        return name + " | Pay: Rs " + pay + " | Slot: " + slotStr;
    }
}

public class HrParkingMiniSystem {
    public static void main(String[] args) {
        ParkingSlot p1 = new ParkingSlot("A1", 4, 2);
        ParkingSlot p2 = new ParkingSlot("A2", 5, 3);

        ManagerEmployee m1 = new ManagerEmployee("E101", "Divya", 70000, 8000);
        Employee e1 = new Employee("E102", "Karan", 40000);
        Employee e2 = new Employee("E103", "Meera", 10000);

        CompanyEmployeeRecord r1 = new CompanyEmployeeRecord("Divya", "E101", m1, p1);
        CompanyEmployeeRecord r2 = new CompanyEmployeeRecord("Karan", "E102", e1, p2);
        CompanyEmployeeRecord r3 = new CompanyEmployeeRecord("Meera", "E103", e2, null);

        System.out.println(r1.fullProfile());
        System.out.println(r2.fullProfile());
        System.out.println(r3.fullProfile());
        System.out.println("Total records: " + CompanyEmployeeRecord.totalRecords);
    }
}