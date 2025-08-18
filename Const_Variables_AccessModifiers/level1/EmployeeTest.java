class Employee {
    public int employeeID;
    protected String department;
    private double salary;

    Employee(int employeeID, String department, double salary) {
        this.employeeID = employeeID;
        this.department = department;
        this.salary = salary;
    }

    public void setSalary(double salary) { this.salary = salary; }
    public double getSalary() { return salary; }
}

class Manager extends Employee {
    String team;
    Manager(int id, String dept, double sal, String team) {
        super(id, dept, sal);
        this.team = team;
    }
    void display() {
        System.out.println(employeeID + " | " + department + " | " + getSalary() + " | " + team);
    }
}

public class EmployeeTest {
    public static void main(String[] args) {
        Employee e = new Employee(1, "HR", 40000);
        e.setSalary(45000);
        System.out.println(e.getSalary());

        Manager m = new Manager(2, "IT", 60000, "Backend");
        m.display();
    }
}
