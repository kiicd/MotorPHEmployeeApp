package motorph;

public class Timesheet {

    // Attributes
    private int timesheetID;
    private String date;
    private String timeIn;
    private String timeOut;
    private double hoursWorked;
    private String status;
    private Employee employee;

    // Constructor
    public Timesheet(int timesheetID, String date, Employee employee) {
        this.timesheetID = timesheetID;
        this.date = date;
        this.employee = employee;
        this.status = "Open";
        this.hoursWorked = 0;
    }

    // Methods
    public void clockIn(String timeIn) {
        this.timeIn = timeIn;
        System.out.println(employee.getFullName() + " clocked in at " + timeIn + " on " + date);
    }

    public void clockOut(String timeOut) {
        this.timeOut = timeOut;
        System.out.println(employee.getFullName() + " clocked out at " + timeOut + " on " + date);
    }

    public double computeHoursWorked(double hours) {
        this.hoursWorked = hours;
        System.out.println("Hours worked on " + date + ": " + hoursWorked);
        return hoursWorked;
    }

    public void submitForApproval() {
        this.status = "Pending";
        System.out.println("Timesheet for " + date + " submitted for approval.");
    }

    public String getStatus() {
        System.out.println("Timesheet status: " + status);
        return status;
    }

    // Getters
    public int getTimesheetID()   { return timesheetID; }
    public String getDate()       { return date; }
    public String getTimeIn()     { return timeIn; }
    public String getTimeOut()    { return timeOut; }
    public double getHoursWorked() { return hoursWorked; }
    public Employee getEmployee() { return employee; }

    // Setter
    public void setStatus(String status) { this.status = status; }
}
