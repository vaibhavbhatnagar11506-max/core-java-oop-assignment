public class Employee {
    int empId;
    String empName;
    double salary;
    static String companyName = "IT Training Institute";

    public Employee(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    public void displayEmployee() {
        System.out.println("ID: " + empId + " | Name: " + empName + " | Salary: " + salary + " | Company: " + companyName);
    }
}