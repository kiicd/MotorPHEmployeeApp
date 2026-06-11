package motorph;

public class LeaveRequest {

    // Attributes
    private int leaveID;
    private String leaveType;
    private String startDate;
    private String endDate;
    private String reason;
    private String status;
    private Employee employee;

    // Constructor
    public LeaveRequest(int leaveID, String leaveType, String startDate,
                        String endDate, String reason, Employee employee) {
        this.leaveID = leaveID;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = "Draft";
        this.employee = employee;
    }

    // Methods
    public void submit() {
        this.status = "Pending";
        System.out.println(employee.getFullName() + " submitted a " + leaveType
                + " leave from " + startDate + " to " + endDate);
    }

    public void approve() {
        this.status = "Approved";
        System.out.println("Leave request approved for " + employee.getFullName());
    }

    public void reject() {
        this.status = "Rejected";
        System.out.println("Leave request rejected for " + employee.getFullName());
    }

    public int getDuration() {
        // Simplified: returns a placeholder duration
        // In a full implementation, calculate actual days between startDate and endDate
        System.out.println("Leave type: " + leaveType + " | From: " + startDate + " To: " + endDate);
        return 1;
    }

    public String getStatus() {
        System.out.println("Leave request status: " + status);
        return status;
    }

    // Getters
    public int getLeaveID()       { return leaveID; }
    public String getLeaveType()  { return leaveType; }
    public String getStartDate()  { return startDate; }
    public String getEndDate()    { return endDate; }
    public String getReason()     { return reason; }
    public Employee getEmployee() { return employee; }
}
