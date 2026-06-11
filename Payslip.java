package motorph;

import java.util.ArrayList;
import java.util.List;

public class Payslip {

    // Attributes
    private int payslipID;
    private double grossPay;
    private double totalDeductions;
    private double netPay;
    private double riceSubsidy;
    private double phoneAllowance;
    private double clothingAllowance;
    private Employee employee;
    private List<Deduction> deductions;

    // Constructor
    public Payslip(int payslipID, Employee employee,
                   double riceSubsidy, double phoneAllowance, double clothingAllowance) {
        this.payslipID = payslipID;
        this.employee = employee;
        this.riceSubsidy = riceSubsidy;
        this.phoneAllowance = phoneAllowance;
        this.clothingAllowance = clothingAllowance;
        this.deductions = new ArrayList<>();
    }

    // Methods
    public double computeGrossPay() {
        grossPay = employee.getBasicSalary() + riceSubsidy + phoneAllowance + clothingAllowance;
        System.out.println("Gross pay for " + employee.getFullName() + ": " + grossPay);
        return grossPay;
    }

    public double computeDeductions() {
        totalDeductions = 0;
        for (Deduction d : deductions) {
            totalDeductions += d.getAmount();
        }
        System.out.println("Total deductions: " + totalDeductions);
        return totalDeductions;
    }

    public double computeNetPay() {
        computeGrossPay();
        computeDeductions();
        netPay = grossPay - totalDeductions;
        System.out.println("Net pay for " + employee.getFullName() + ": " + netPay);
        return netPay;
    }

    public void generatePDF() {
        System.out.println("---- PAYSLIP ----");
        System.out.println("Employee     : " + employee.getFullName());
        System.out.println("Basic Salary : " + employee.getBasicSalary());
        System.out.println("Rice Subsidy : " + riceSubsidy);
        System.out.println("Phone Allow. : " + phoneAllowance);
        System.out.println("Clothing All.: " + clothingAllowance);
        System.out.println("Gross Pay    : " + grossPay);
        System.out.println("Deductions   : " + totalDeductions);
        System.out.println("Net Pay      : " + netPay);
        System.out.println("-----------------");
        System.out.println("Payslip PDF generated for " + employee.getFullName());
    }

    public void viewPayslip() {
        computeNetPay();
        generatePDF();
    }

    public void addDeduction(Deduction deduction) {
        deductions.add(deduction);
        System.out.println("Deduction added: " + deduction.getType()
                + " | Amount: " + deduction.getAmount());
    }

    // Getters
    public int getPayslipID()         { return payslipID; }
    public double getGrossPay()       { return grossPay; }
    public double getTotalDeductions() { return totalDeductions; }
    public double getNetPay()         { return netPay; }
    public Employee getEmployee()     { return employee; }
    public List<Deduction> getDeductions() { return deductions; }
}
