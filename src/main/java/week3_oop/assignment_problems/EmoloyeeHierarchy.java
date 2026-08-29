package week3_oop.assigment_problems;

class Employee {
    private String empId;
    private String empName;
    private double salary;

    public Employee(String empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }
}

class ManagerEmployee extends Employee {
    private double teamBonus;

    public ManagerEmployee(String empId, String empName, double salary, double teamBonus) {
        super(empId, empName, salary);
        this.teamBonus = teamBonus;
    }

    public double effectiveSalary() {
        return getSalary() + teamBonus;
    }
}

class InternEmployee extends Employee {
    private double stipendCap;

    public InternEmployee(String empId, String empName, double salary, double stipendCap) {
        super(empId, empName, salary);
        this.stipendCap = stipendCap;
    }

    public double effectiveSalary() {
        return Math.min(getSalary(), stipendCap);
    }
}

public class EmployeeHierarchy {
    public static void main(String[] args) {
        Employee plain = new Employee("E1", "John", 40000);
        ManagerEmployee mgr = new ManagerEmployee("E2", "Alice", 70000, 8000);
        InternEmployee intern = new InternEmployee("E3", "Bob", 12000, 10000);

        System.out.println("Plain employee pay: Rs " + plain.getSalary());
        if (mgr instanceof ManagerEmployee) System.out.println("Manager effective pay: Rs " + mgr.effectiveSalary());
        if (intern instanceof InternEmployee) System.out.println("Intern effective pay: Rs " + intern.effectiveSalary());
    }
}