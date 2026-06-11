package motorph;

import java.util.ArrayList;
import java.util.List;

public class Payroll {

    // Attributes
    private int payrollID;
    private String payPeriodStart;
    private String payPeriodEnd;
    private String runDate;
    private String status;
    private List<Payslip> payslips;

    // Constructor
    public Payroll(int payrollID, String payPeriodStart, String payPeriodEnd, String runDate) {
        this.payrollID = payrollID;
        this.payPeriodStart = payPeriodStart;
        this.payPeriodEnd = payPeriodEnd;
        this.runDate = runDate;
        this.status = "Draft";
        this.payslips = new ArrayList<>();
    }

    // Methods
    public void runPayroll() {
        this.status = "Processing";
        System.out.println("Running payroll for period: "
                + payPeriodStart + " to " + payPeriodEnd);
        for (Payslip ps : payslips) {
            ps.computeNetPay();
        }
        this.status = "Processed";
        System.out.println("Payroll run complete. Total payslips: " + payslips.size());
    }

    public void approvePayroll() {
        if (status.equals("Processed")) {
            this.status = "Approved";
            System.out.println("Payroll approved for period: "
                    + payPeriodStart + " to " + payPeriodEnd);
        } else {
            System.out.println("Payroll must be processed before it can be approved.");
        }
    }

    public void generatePayslips(List<Employee> employees) {
        for (Employee emp : employees) {
            Payslip payslip = new Payslip(
                    payslips.size() + 1,
                    emp,
                    1500,   // rice subsidy
                    1000,   // phone allowance
                    1000    // clothing allowance
            );

            Deduction sss       = new Deduction(1, "SSS");
            Deduction philHealth = new Deduction(2, "PhilHealth");
            Deduction pagIbig   = new Deduction(3, "Pag-IBIG");
            Deduction tax       = new Deduction(4, "Withholding Tax");

            double gross = emp.getBasicSalary() + 1500 + 1000 + 1000;
            sss.computeSSS(emp.getBasicSalary());
            philHealth.computePhilHealth(emp.getBasicSalary());
            pagIbig.computePagIbig(emp.getBasicSalary());

            double taxableIncome = gross - sss.getAmount()
                    - philHealth.getAmount() - pagIbig.getAmount();
            tax.computeTax(taxableIncome);

            payslip.addDeduction(sss);
            payslip.addDeduction(philHealth);
            payslip.addDeduction(pagIbig);
            payslip.addDeduction(tax);

            payslips.add(payslip);
            System.out.println("Payslip generated for: " + emp.getFullName());
        }
    }

    public String getPayPeriod() {
        String period = payPeriodStart + " to " + payPeriodEnd;
        System.out.println("Pay period: " + period);
        return period;
    }

    // Getters
    public int getPayrollID()          { return payrollID; }
    public String getPayPeriodStart()  { return payPeriodStart; }
    public String getPayPeriodEnd()    { return payPeriodEnd; }
    public String getRunDate()         { return runDate; }
    public String getStatus()          { return status; }
    public List<Payslip> getPayslips() { return payslips; }
}
