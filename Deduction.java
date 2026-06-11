package motorph;

public class Deduction {

    // Attributes
    private int deductionID;
    private String type;
    private double amount;

    // Constructor
    public Deduction(int deductionID, String type) {
        this.deductionID = deductionID;
        this.type = type;
        this.amount = 0;
    }

    // Methods — government contribution computations (simplified brackets)

    public double computeSSS(double grossPay) {
        // Simplified: 4.5% employee share, capped at monthly salary credit of 30,000
        double msc = Math.min(grossPay, 30000);
        amount = Math.round(msc * 0.045 * 100.0) / 100.0;
        System.out.println("SSS deduction: " + amount);
        return amount;
    }

    public double computePhilHealth(double grossPay) {
        // PhilHealth: 5% total premium, employee pays half (2.5%)
        // Monthly basic salary cap at 100,000 for premium computation
        double capped = Math.min(grossPay, 100000);
        amount = Math.round(capped * 0.025 * 100.0) / 100.0;
        System.out.println("PhilHealth deduction: " + amount);
        return amount;
    }

    public double computePagIbig(double grossPay) {
        // Pag-IBIG: 2% employee share, max contribution 100 per month
        amount = Math.min(grossPay * 0.02, 100);
        System.out.println("Pag-IBIG deduction: " + amount);
        return amount;
    }

    public double computeTax(double taxableIncome) {
        // Simplified BIR withholding tax table (monthly)
        double tax;
        if (taxableIncome <= 20833) {
            tax = 0;
        } else if (taxableIncome <= 33333) {
            tax = (taxableIncome - 20833) * 0.20;
        } else if (taxableIncome <= 66667) {
            tax = 2500 + (taxableIncome - 33333) * 0.25;
        } else if (taxableIncome <= 166667) {
            tax = 10833 + (taxableIncome - 66667) * 0.30;
        } else if (taxableIncome <= 666667) {
            tax = 40833 + (taxableIncome - 166667) * 0.32;
        } else {
            tax = 200833 + (taxableIncome - 666667) * 0.35;
        }
        amount = Math.round(tax * 100.0) / 100.0;
        System.out.println("Withholding tax: " + amount);
        return amount;
    }

    // Getters
    public int getDeductionID() { return deductionID; }
    public String getType()     { return type; }
    public double getAmount()   { return amount; }

    // Setter
    public void setAmount(double amount) { this.amount = amount; }
}
