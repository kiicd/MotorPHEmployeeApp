package motorph;

public class OvertimeRequest {

    // Attributes
    private int overtimeID;
    private String date;
    private double hoursRequested;
    private String reason;
    private String status;
    private Employee employee;

    // Constructor
    public OvertimeRequest(int overtimeID, String date, double hoursRequested,
                           String reason, Employee employee) {
        this.overtimeID = overtimeID;
        this.date = date;
        this.hoursRequested = hoursRequested;
        this.reason = reason;
        this.status = "Draft";
        this.employee = employee;
    }

    // Methods
    public void submit() {
        this.status = "Pending";
        System.out.println("Overtime request submitted by "
                + employee.getFullName() + " for " + hoursRequested + " hours on " + date);
    }

    public void approve() {
        this.status = "Approved";
        System.out.println("Overtime request approved for " + employee.getFullName()
                + " on " + date);
    }

    public void reject() {
        this.status = "Rejected";
        System.out.println("Overtime request rejected for " + employee.getFullName()
                + " on " + date);
    }

    public String getStatus() {
        System.out.println("Overtime request status: " + status);
        return status;
    }

    // Getters
    public int getOvertimeID()       { return overtimeID; }
    public String getDate()          { return date; }
    public double getHoursRequested() { return hoursRequested; }
    public String getReason()        { return reason; }
    public Employee getEmployee()    { return employee; }
}
