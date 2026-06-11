package motorph;

import java.util.ArrayList;
import java.util.List;

public class Department {

    // Attributes
    private int departmentID;
    private String departmentName;
    private List<Employee> employees;

    // Constructor
    public Department(int departmentID, String departmentName) {
        this.departmentID = departmentID;
        this.departmentName = departmentName;
        this.employees = new ArrayList<>();
    }

    // Methods
    public int getEmployeeCount() {
        int count = employees.size();
        System.out.println("Employee count in " + departmentName + ": " + count);
        return count;
    }

    public String getDepartmentName() {
        System.out.println("Department: " + departmentName);
        return departmentName;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        System.out.println(employee.getFullName() + " added to " + departmentName);
    }

    // Getters
    public int getDepartmentID()          { return departmentID; }
    public List<Employee> getEmployees()  { return employees; }
}
