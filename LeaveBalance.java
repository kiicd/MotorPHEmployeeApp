package motorph;

public class LeaveBalance {

    // Attributes
    private int balanceID;
    private String leaveType;
    private double remainingDays;
    private int year;
    private Employee employee;

    // Constructor
    public LeaveBalance(int balanceID, String leaveType,
                        double remainingDays, int year, Employee employee) {
        this.balanceID = balanceID;
        this.leaveType = leaveType;
        this.remainingDays = remainingDays;
        this.year = year;
        this.employee = employee;
    }

    // Methods
    public void deductLeave(double days) {
        if (days > remainingDays) {
            System.out.println("Insufficient leave balance for " + employee.getFullName()
                    + ". Available: " + remainingDays + " days.");
        } else {
            remainingDays -= days;
            System.out.println(days + " day(s) deducted from " + leaveType
                    + " balance. Remaining: " + remainingDays);
        }
    }

    public double getRemainingBalance() {
        System.out.println(employee.getFullName() + " | " + leaveType
                + " balance (" + year + "): " + remainingDays + " days");
        return remainingDays;
    }

    public void resetAnnualBalance(double newBalance, int newYear) {
        this.remainingDays = newBalance;
        this.year = newYear;
        System.out.println(leaveType + " balance reset to " + newBalance
                + " days for year " + newYear);
    }

    // Getters
    public int getBalanceID()    { return balanceID; }
    public String getLeaveType() { return leaveType; }
    public int getYear()         { return year; }
    public Employee getEmployee() { return employee; }
}
