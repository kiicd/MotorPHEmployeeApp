package motorph;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

/**
 * MPHCR01 - Feature 1
 * MotorPH Employee App - Graphical User Interface
 * Converts the console-based app into an interactive Swing GUI.
 *
 * Inputs  : Employee Number, Employee Name, Pay Coverage (Start & End Date)
 * Actions : Compute Payroll, Clear Fields
 */
public class MotorPHGUI extends JFrame {

    // ---------------------------------------------------------------
    // GUI Components
    // ---------------------------------------------------------------

    // Input fields
    private JTextField employeeNumberField;
    private JTextField employeeNameField;
    private JTextField payCoverageStartField;
    private JTextField payCoverageEndField;

    // Output area
    private JTextArea resultArea;

    // Buttons
    private JButton computeButton;
    private JButton clearButton;

    // ---------------------------------------------------------------
    // Constructor — builds the window
    // ---------------------------------------------------------------
    public MotorPHGUI() {
        setTitle("MotorPH Employee App");
        setSize(520, 580);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
        attachEventHandlers();

        setVisible(true);
    }

    // ---------------------------------------------------------------
    // GUI CREATION — layout and components
    // ---------------------------------------------------------------
    private void initComponents() {

        // Main panel with padding
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        mainPanel.setBackground(Color.WHITE);

        // --- Header ---
        JLabel headerLabel = new JLabel("MotorPH Employee Payroll");
        headerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        headerLabel.setForeground(new Color(0, 82, 165));
        headerLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subHeaderLabel = new JLabel("MPHCR01 - Feature 1: Employee Payroll Input Form");
        subHeaderLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        subHeaderLabel.setForeground(Color.GRAY);
        subHeaderLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JSeparator separator = new JSeparator();
        separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        separator.setForeground(new Color(0, 82, 165));

        // --- Input Panel (GridLayout) ---
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 12));
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(new TitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                "Employee Information",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 12),
                new Color(0, 82, 165)
        ));
        inputPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        inputPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 160));

        // Row 1: Employee Number
        JLabel empNumberLabel = new JLabel("Employee Number: *");
        empNumberLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        employeeNumberField = new JTextField();
        employeeNumberField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        employeeNumberField.setToolTipText("Enter a valid numeric Employee ID (e.g. 1001)");

        // Row 2: Employee Name
        JLabel empNameLabel = new JLabel("Employee Name: *");
        empNameLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        employeeNameField = new JTextField();
        employeeNameField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        employeeNameField.setToolTipText("Enter full name (e.g. Maria Santos)");

        // Row 3: Pay Coverage Start
        JLabel payStartLabel = new JLabel("Pay Coverage Start: *");
        payStartLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        payCoverageStartField = new JTextField();
        payCoverageStartField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        payCoverageStartField.setToolTipText("Format: YYYY-MM-DD (e.g. 2025-06-01)");

        // Row 4: Pay Coverage End
        JLabel payEndLabel = new JLabel("Pay Coverage End: *");
        payEndLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        payCoverageEndField = new JTextField();
        payCoverageEndField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        payCoverageEndField.setToolTipText("Format: YYYY-MM-DD (e.g. 2025-06-15)");

        inputPanel.add(empNumberLabel);
        inputPanel.add(employeeNumberField);
        inputPanel.add(empNameLabel);
        inputPanel.add(employeeNameField);
        inputPanel.add(payStartLabel);
        inputPanel.add(payCoverageStartField);
        inputPanel.add(payEndLabel);
        inputPanel.add(payCoverageEndField);

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("SansSerif", Font.PLAIN, 13));
        clearButton.setPreferredSize(new Dimension(110, 35));
        clearButton.setBackground(new Color(240, 240, 240));
        clearButton.setFocusPainted(false);

        computeButton = new JButton("Compute Payroll");
        computeButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        computeButton.setPreferredSize(new Dimension(150, 35));
        computeButton.setBackground(new Color(0, 82, 165));
        computeButton.setForeground(Color.WHITE);
        computeButton.setFocusPainted(false);

        buttonPanel.add(clearButton);
        buttonPanel.add(computeButton);

        // --- Result Area ---
        JLabel resultLabel = new JLabel("Payroll Summary");
        resultLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        resultLabel.setForeground(new Color(0, 82, 165));
        resultLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        resultArea = new JTextArea(12, 40);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultArea.setEditable(false);
        resultArea.setBackground(new Color(245, 245, 245));
        resultArea.setBorder(new EmptyBorder(10, 10, 10, 10));
        resultArea.setText("Payroll summary will appear here after computation.");

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setAlignmentX(Component.LEFT_ALIGNMENT);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));

        // --- Required fields note ---
        JLabel noteLabel = new JLabel("* All fields are required.");
        noteLabel.setFont(new Font("SansSerif", Font.ITALIC, 11));
        noteLabel.setForeground(Color.GRAY);
        noteLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // --- Assemble main panel ---
        mainPanel.add(headerLabel);
        mainPanel.add(Box.createVerticalStrut(2));
        mainPanel.add(subHeaderLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(separator);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(inputPanel);
        mainPanel.add(Box.createVerticalStrut(8));
        mainPanel.add(noteLabel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(resultLabel);
        mainPanel.add(Box.createVerticalStrut(6));
        mainPanel.add(scrollPane);

        add(mainPanel);
    }

    // ---------------------------------------------------------------
    // EVENT HANDLING — button listeners
    // ---------------------------------------------------------------
    private void attachEventHandlers() {

        // --- Compute Payroll button ---
        computeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                computePayroll();
            }
        });

        // --- Clear button ---
        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });

        // Allow Enter key on Compute button
        getRootPane().setDefaultButton(computeButton);
    }

    // ---------------------------------------------------------------
    // PAYROLL COMPUTATION with EXCEPTION HANDLING
    // ---------------------------------------------------------------
    private void computePayroll() {
        try {
            // --- VALIDATION 1: Check for empty fields ---
            String empNumberText = employeeNumberField.getText().trim();
            String empName       = employeeNameField.getText().trim();
            String payStart      = payCoverageStartField.getText().trim();
            String payEnd        = payCoverageEndField.getText().trim();

            if (empNumberText.isEmpty()) {
                throw new IllegalArgumentException("Employee Number is required.");
            }
            if (empName.isEmpty()) {
                throw new IllegalArgumentException("Employee Name is required.");
            }
            if (payStart.isEmpty()) {
                throw new IllegalArgumentException("Pay Coverage Start date is required.");
            }
            if (payEnd.isEmpty()) {
                throw new IllegalArgumentException("Pay Coverage End date is required.");
            }

            // --- VALIDATION 2: Employee Number must be a positive integer ---
            int employeeNumber = Integer.parseInt(empNumberText);
            if (employeeNumber <= 0) {
                throw new IllegalArgumentException("Employee Number must be a positive number.");
            }

            // --- VALIDATION 3: Date format check (YYYY-MM-DD) ---
            if (!payStart.matches("\\d{4}-\\d{2}-\\d{2}")) {
                throw new IllegalArgumentException(
                        "Pay Coverage Start must be in YYYY-MM-DD format (e.g. 2025-06-01).");
            }
            if (!payEnd.matches("\\d{4}-\\d{2}-\\d{2}")) {
                throw new IllegalArgumentException(
                        "Pay Coverage End must be in YYYY-MM-DD format (e.g. 2025-06-15).");
            }

            // --- Build Employee and compute payroll using existing classes ---
            // Split name: assume "First Last" format
            String[] nameParts = empName.split(" ", 2);
            String firstName = nameParts[0];
            String lastName  = nameParts.length > 1 ? nameParts[1] : "";

            // Create a sample Employee using the existing Employee class
            Employee employee = new Employee(
                    employeeNumber,
                    lastName,
                    firstName,
                    "N/A",          // birthdate
                    "N/A",          // address
                    "N/A",          // phone
                    "N/A",          // SSS
                    "N/A",          // PhilHealth
                    "N/A",          // Pag-IBIG
                    "N/A",          // TIN
                    "Regular",      // status
                    35000.00        // default basic salary
            );

            // Compute deductions using existing Deduction class
            Deduction sss        = new Deduction(1, "SSS");
            Deduction philHealth = new Deduction(2, "PhilHealth");
            Deduction pagIbig    = new Deduction(3, "Pag-IBIG");
            Deduction tax        = new Deduction(4, "Withholding Tax");

            double basicSalary      = employee.getBasicSalary();
            double riceSubsidy      = 1500.00;
            double phoneAllowance   = 1000.00;
            double clothingAllowance = 1000.00;
            double grossPay         = basicSalary + riceSubsidy + phoneAllowance + clothingAllowance;

            double sssAmount         = sss.computeSSS(basicSalary);
            double philHealthAmount  = philHealth.computePhilHealth(basicSalary);
            double pagIbigAmount     = pagIbig.computePagIbig(basicSalary);
            double taxableIncome     = grossPay - sssAmount - philHealthAmount - pagIbigAmount;
            double taxAmount         = tax.computeTax(taxableIncome);
            double totalDeductions   = sssAmount + philHealthAmount + pagIbigAmount + taxAmount;
            double netPay            = grossPay - totalDeductions;

            // --- Display result in the result area ---
            String result =
                "========================================\n" +
                "         MOTORPH PAYROLL SUMMARY        \n" +
                "========================================\n" +
                String.format("Employee No.  : %d%n", employeeNumber) +
                String.format("Employee Name : %s%n", employee.getFullName()
                        .replace("Full Name: ", "")) +
                String.format("Pay Coverage  : %s to %s%n", payStart, payEnd) +
                "----------------------------------------\n" +
                "EARNINGS\n" +
                String.format("  Basic Salary       : PHP %,.2f%n", basicSalary) +
                String.format("  Rice Subsidy       : PHP %,.2f%n", riceSubsidy) +
                String.format("  Phone Allowance    : PHP %,.2f%n", phoneAllowance) +
                String.format("  Clothing Allowance : PHP %,.2f%n", clothingAllowance) +
                String.format("  GROSS PAY          : PHP %,.2f%n", grossPay) +
                "----------------------------------------\n" +
                "DEDUCTIONS\n" +
                String.format("  SSS                : PHP %,.2f%n", sssAmount) +
                String.format("  PhilHealth         : PHP %,.2f%n", philHealthAmount) +
                String.format("  Pag-IBIG           : PHP %,.2f%n", pagIbigAmount) +
                String.format("  Withholding Tax    : PHP %,.2f%n", taxAmount) +
                String.format("  TOTAL DEDUCTIONS   : PHP %,.2f%n", totalDeductions) +
                "========================================\n" +
                String.format("  NET PAY            : PHP %,.2f%n", netPay) +
                "========================================\n";

            resultArea.setText(result);

        } catch (NumberFormatException ex) {
            // Triggered when Employee Number contains letters or symbols
            JOptionPane.showMessageDialog(this,
                    "Employee Number must be a valid number.\nExample: 1001",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE);

        } catch (IllegalArgumentException ex) {
            // Triggered by our custom validation checks
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Missing or Invalid Input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---------------------------------------------------------------
    // CLEAR all input fields and reset result area
    // ---------------------------------------------------------------
    private void clearFields() {
        employeeNumberField.setText("");
        employeeNameField.setText("");
        payCoverageStartField.setText("");
        payCoverageEndField.setText("");
        resultArea.setText("Payroll summary will appear here after computation.");
        employeeNumberField.requestFocus();
    }

    // ---------------------------------------------------------------
    // MAIN — launch the GUI
    // ---------------------------------------------------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MotorPHGUI();
            }
        });
    }
}
