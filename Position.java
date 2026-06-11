package motorph;

public class Position {

    // Attributes
    private int positionID;
    private String positionTitle;
    private double baseSalaryRate;

    // Constructor
    public Position(int positionID, String positionTitle, double baseSalaryRate) {
        this.positionID = positionID;
        this.positionTitle = positionTitle;
        this.baseSalaryRate = baseSalaryRate;
    }

    // Methods
    public double getSalaryRate() {
        System.out.println("Base salary rate for " + positionTitle + ": " + baseSalaryRate);
        return baseSalaryRate;
    }

    // Getters
    public int getPositionID()       { return positionID; }
    public String getPositionTitle() { return positionTitle; }

    // Setter
    public void setBaseSalaryRate(double baseSalaryRate) {
        this.baseSalaryRate = baseSalaryRate;
        System.out.println("Salary rate updated for " + positionTitle + ": " + baseSalaryRate);
    }
}
