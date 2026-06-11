package motorph;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   MotorPH Employee App - Demo");
        System.out.println("========================================\n");

        // --- Departments ---
        System.out.println("--- Departments and Positions ---");
        Department execDept    = new Department(1, "Executive");
        Department itDept      = new Department(2, "IT Operations and Systems");
        Department accountsDept = new Department(3, "Accounts");
        Department hrDept      = new Department(4, "Human Resources");
        Department financeDept = new Department(5, "Finance");
        Department salesDept   = new Department(6, "Sales and Marketing");
        Department supplyDept  = new Department(7, "Supply Chain and Logistics");
        Department csDept      = new Department(8, "Customer Service and Relations");

        // --- Positions ---
        Position ceo            = new Position(1, "Chief Executive Officer", 90000);
        Position coo            = new Position(2, "Chief Operating Officer", 80000);
        Position cfo            = new Position(3, "Chief Finance Officer", 80000);
        Position cmo            = new Position(4, "Chief Marketing Officer", 80000);
        Position itOps          = new Position(5, "IT Operations and Systems", 50000);
        Position accountsMgr    = new Position(6, "Accounts Manager", 50000);
        Position hrManager      = new Position(7, "Human Resources Manager", 50000);
        Position accountingHead = new Position(8, "Accounting Head", 50000);
        Position salesMktg      = new Position(9, "Sales and Marketing", 45000);
        Position supplyChain    = new Position(10, "Supply Chain and Logistics", 45000);
        Position customerSvc    = new Position(11, "Customer Service and Relations", 45000);

        ceo.getSalaryRate();
        hrDept.getDepartmentName();

        // --- Employees ---
        System.out.println("\n--- Employees ---");
        Employee emp1  = new Employee(
                1001, "Garcia III", "Manuel",
                "1970-05-10", "789 Ayala Ave, Makati", "09171000001",
                "10-0000001-0", "10-000000001-1", "1000-0001-00",
                "100-000-001-000", "Regular", 90000);

        Employee emp2  = new Employee(
                1002, "Lim", "Antonio",
                "1975-08-20", "12 EDSA, Mandaluyong", "09171000002",
                "10-0000002-0", "10-000000002-1", "1000-0002-00",
                "100-000-002-000", "Regular", 80000);

        Employee emp3  = new Employee(
                1003, "Aquino", "Bianca Sofia",
                "1978-11-30", "34 Ortigas Ave, Pasig", "09171000003",
                "10-0000003-0", "10-000000003-1", "1000-0003-00",
                "100-000-003-000", "Regular", 80000);

        Employee emp4  = new Employee(
                1004, "Reyes", "Isabella",
                "1980-02-14", "56 Commonwealth Ave, QC", "09171000004",
                "10-0000004-0", "10-000000004-1", "1000-0004-00",
                "100-000-004-000", "Regular", 80000);

        Employee emp5  = new Employee(
                1005, "Hernandez", "Eduard",
                "1988-06-25", "78 Katipunan Ave, QC", "09171000005",
                "10-0000005-0", "10-000000005-1", "1000-0005-00",
                "100-000-005-000", "Regular", 50000);

        Employee emp6  = new Employee(
                1006, "Romualdez", "Fredrick",
                "1985-09-12", "90 Shaw Blvd, Mandaluyong", "09171000006",
                "10-0000006-0", "10-000000006-1", "1000-0006-00",
                "100-000-006-000", "Regular", 50000);

        Employee emp7  = new Employee(
                1007, "Villanueva", "Andrea Mae",
                "1990-03-18", "11 Tomas Morato, QC", "09171000007",
                "10-0000007-0", "10-000000007-1", "1000-0007-00",
                "100-000-007-000", "Regular", 50000);

        Employee emp8  = new Employee(
                1008, "Alvaro", "Roderick",
                "1987-07-04", "22 Buendia Ave, Makati", "09171000008",
                "10-0000008-0", "10-000000008-1", "1000-0008-00",
                "100-000-008-000", "Regular", 50000);

        Employee emp9  = new Employee(
                1009, "Castro", "John Rafael",
                "1992-01-09", "33 Timog Ave, QC", "09171000009",
                "10-0000009-0", "10-000000009-1", "1000-0009-00",
                "100-000-009-000", "Regular", 45000);

        Employee emp10 = new Employee(
                1010, "Martinez", "Carlos Ian",
                "1991-04-27", "44 Alabang-Zapote Rd, Muntinlupa", "09171000010",
                "10-0000010-0", "10-000000010-1", "1000-0010-00",
                "100-000-010-000", "Regular", 45000);

        Employee emp11 = new Employee(
                1011, "Santos", "Beatriz",
                "1993-12-03", "55 Roxas Blvd, Manila", "09171000011",
                "10-0000011-0", "10-000000011-1", "1000-0011-00",
                "100-000-011-000", "Regular", 45000);

        // Assign to departments
        execDept.addEmployee(emp1);
        execDept.addEmployee(emp2);
        execDept.addEmployee(emp3);
        execDept.addEmployee(emp4);
        itDept.addEmployee(emp5);
        accountsDept.addEmployee(emp6);
        hrDept.addEmployee(emp7);
        financeDept.addEmployee(emp8);
        salesDept.addEmployee(emp9);
        supplyDept.addEmployee(emp10);
        csDept.addEmployee(emp11);

        emp1.getFullName();
        emp7.getEmployeeDetails();
        hrDept.getEmployeeCount();

        // --- Roles and Users ---
        System.out.println("\n--- Roles and Users ---");
        Role adminRole    = new Role(1, "Admin");
        Role hrRole       = new Role(2, "HR Officer");
        Role employeeRole = new Role(3, "Regular Employee");

        adminRole.assignRole("VIEW_PAYROLL");
        adminRole.assignRole("APPROVE_LEAVE");
        adminRole.assignRole("RUN_PAYROLL");
        hrRole.assignRole("APPROVE_LEAVE");
        hrRole.assignRole("VIEW_PAYROLL");
        employeeRole.assignRole("VIEW_OWN_PAYSLIP");
        employeeRole.assignRole("FILE_LEAVE");
        adminRole.hasPermission("RUN_PAYROLL");

        User user1 = new User(1, "mgarcia",     "password123", emp1,  adminRole);
        User user2 = new User(2, "avillanueva", "password456", emp7,  hrRole);
        User user3 = new User(3, "jalvaro",     "password789", emp8,  employeeRole);
        user1.login("password123");
        user2.login("wrongpassword");
        user1.isAuthenticated();

        // --- Timesheet ---
        System.out.println("\n--- Timesheet ---");
        Timesheet ts1 = new Timesheet(1, "2025-06-01", emp9);
        ts1.clockIn("08:00");
        ts1.clockOut("17:00");
        ts1.computeHoursWorked(9.0);
        ts1.submitForApproval();
        ts1.getStatus();

        // --- Overtime Request ---
        System.out.println("\n--- Overtime Request ---");
        OvertimeRequest ot1 = new OvertimeRequest(
                1, "2025-06-01", 2.0, "End-of-month sales report", emp9
        );
        ot1.submit();
        ot1.approve();
        ot1.getStatus();

        // --- Leave Request and Balance ---
        System.out.println("\n--- Leave Request and Balance ---");
        LeaveBalance lb1 = new LeaveBalance(1, "Vacation Leave", 15, 2025, emp7);
        lb1.getRemainingBalance();

        LeaveRequest lr1 = new LeaveRequest(
                1, "Vacation Leave", "2025-06-10", "2025-06-12",
                "Personal trip", emp7
        );
        lr1.submit();
        lr1.getDuration();
        lr1.approve();
        lb1.deductLeave(3);
        lb1.getRemainingBalance();

        // --- Reimbursement ---
        System.out.println("\n--- Reimbursement Request ---");
        ReimbursementRequest reimb = new ReimbursementRequest(
                1, "Field visit transportation", 850.00, "2025-06-03", emp10
        );
        reimb.submit();
        reimb.approve();
        reimb.getAmount();

        // --- Payroll and Payslips ---
        System.out.println("\n--- Payroll Run ---");
        Payroll payroll = new Payroll(
                1, "2025-06-01", "2025-06-15", "2025-06-15"
        );
        payroll.getPayPeriod();

        List<Employee> allEmployees = new ArrayList<>();
        allEmployees.add(emp1);
        allEmployees.add(emp2);
        allEmployees.add(emp3);
        allEmployees.add(emp4);
        allEmployees.add(emp5);
        allEmployees.add(emp6);
        allEmployees.add(emp7);
        allEmployees.add(emp8);
        allEmployees.add(emp9);
        allEmployees.add(emp10);
        allEmployees.add(emp11);

        payroll.generatePayslips(allEmployees);
        payroll.runPayroll();
        payroll.approvePayroll();

        // View Manuel Garcia III's payslip
        System.out.println("\n--- Viewing Payslip (Manuel Garcia III) ---");
        payroll.getPayslips().get(0).viewPayslip();

        System.out.println("\n========================================");
        System.out.println("   Demo complete.");
        System.out.println("========================================");
    }
}
