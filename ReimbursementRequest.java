package motorph;

public class ReimbursementRequest {

    // Attributes
    private int reimbursementID;
    private String description;
    private double amount;
    private String receiptDate;
    private String status;
    private Employee employee;

    // Constructor
    public ReimbursementRequest(int reimbursementID, String description,
                                double amount, String receiptDate, Employee employee) {
        this.reimbursementID = reimbursementID;
        this.description = description;
        this.amount = amount;
        this.receiptDate = receiptDate;
        this.status = "Draft";
        this.employee = employee;
    }

    // Methods
    public void submit() {
        this.status = "Pending";
        System.out.println(employee.getFullName() + " submitted reimbursement: "
                + description + " | Amount: " + amount);
    }

    public void approve() {
        this.status = "Approved";
        System.out.println("Reimbursement approved for " + employee.getFullName()
                + " | Amount: " + amount);
    }

    public void reject() {
        this.status = "Rejected";
        System.out.println("Reimbursement rejected for " + employee.getFullName());
    }

    public double getAmount() {
        System.out.println("Reimbursement amount: " + amount);
        return amount;
    }

    // Getters
    public int getReimbursementID()  { return reimbursementID; }
    public String getDescription()   { return description; }
    public String getReceiptDate()   { return receiptDate; }
    public String getStatus()        { return status; }
    public Employee getEmployee()    { return employee; }
}
