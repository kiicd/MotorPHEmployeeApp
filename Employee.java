package motorph;

public class Employee {

    // Attributes
    private int employeeID;
    private String lastName;
    private String firstName;
    private String birthdate;
    private String address;
    private String phoneNumber;
    private String sssNumber;
    private String philHealthNumber;
    private String pagIbigNumber;
    private String tinNumber;
    private String status;
    private double basicSalary;

    // Constructor
    public Employee(int employeeID, String lastName, String firstName,
                    String birthdate, String address, String phoneNumber,
                    String sssNumber, String philHealthNumber, String pagIbigNumber,
                    String tinNumber, String status, double basicSalary) {
        this.employeeID = employeeID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthdate = birthdate;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.sssNumber = sssNumber;
        this.philHealthNumber = philHealthNumber;
        this.pagIbigNumber = pagIbigNumber;
        this.tinNumber = tinNumber;
        this.status = status;
        this.basicSalary = basicSalary;
    }

    // Methods
    public String getFullName() {
        String fullName = firstName + " " + lastName;
        System.out.println("Full Name: " + fullName);
        return fullName;
    }

    public String getEmployeeDetails() {
        String details = "ID: " + employeeID
                + " | Name: " + getFullName()
                + " | Status: " + status
                + " | Salary: " + basicSalary;
        System.out.println("Employee Details: " + details);
        return details;
    }

    public void updateContactInfo(String newAddress, String newPhone) {
        this.address = newAddress;
        this.phoneNumber = newPhone;
        System.out.println("Contact info updated for " + getFullName());
    }

    // Getters
    public int getEmployeeID()        { return employeeID; }
    public String getLastName()       { return lastName; }
    public String getFirstName()      { return firstName; }
    public String getBirthdate()      { return birthdate; }
    public String getAddress()        { return address; }
    public String getPhoneNumber()    { return phoneNumber; }
    public String getSssNumber()      { return sssNumber; }
    public String getPhilHealthNumber() { return philHealthNumber; }
    public String getPagIbigNumber()  { return pagIbigNumber; }
    public String getTinNumber()      { return tinNumber; }
    public String getStatus()         { return status; }
    public double getBasicSalary()    { return basicSalary; }

    // Setters
    public void setStatus(String status)           { this.status = status; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }
}
