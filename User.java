package motorph;

public class User {

    // Attributes
    private int userID;
    private String username;
    private String passwordHash;
    private boolean isActive;
    private Employee employee;
    private Role role;

    // Constructor
    public User(int userID, String username, String passwordHash, Employee employee, Role role) {
        this.userID = userID;
        this.username = username;
        this.passwordHash = passwordHash;
        this.isActive = true;
        this.employee = employee;
        this.role = role;
    }

    // Methods
    public boolean login(String enteredPassword) {
        if (isActive && enteredPassword.equals(passwordHash)) {
            System.out.println("Login successful. Welcome, " + employee.getFullName() + "!");
            return true;
        }
        System.out.println("Login failed for username: " + username);
        return false;
    }

    public void logout() {
        System.out.println(employee.getFullName() + " has logged out.");
    }

    public void changePassword(String newPassword) {
        this.passwordHash = newPassword;
        System.out.println("Password updated for user: " + username);
    }

    public boolean isAuthenticated() {
        System.out.println("User " + username + " active status: " + isActive);
        return isActive;
    }

    // Getters
    public int getUserID()       { return userID; }
    public String getUsername()  { return username; }
    public boolean isActive()    { return isActive; }
    public Employee getEmployee() { return employee; }
    public Role getRole()        { return role; }

    // Setter
    public void setActive(boolean active) { this.isActive = active; }
}
