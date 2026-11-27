import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Abstraction: Account is an abstract parent class.
abstract class Account {
    private String accountHolder;
    private String accountNumber;
    protected double balance;

    public Account(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Encapsulation: private data is accessed through getters.
    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Enter an amount greater than zero.");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Enter an amount greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        balance -= amount;
    }

    public abstract String getAccountType();
}

// Inheritance: SavingsAccount inherits Account.
class SavingsAccount extends Account {
    public SavingsAccount(String name, String number, double initialBalance) {
        super(name, number, initialBalance);
    }

    // Polymorphism: overriding the abstract method.
    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}

// GUI application using Java Swing.
public class BankingGUI extends JFrame {
    private JTextField nameField;
    private JTextField accountField;
    private JTextField initialBalanceField;
    private JTextField amountField;
    private JLabel statusLabel;
    private JLabel balanceLabel;

    private Account account;

    public BankingGUI() {
        setTitle("Banking Application - OOP");
        setSize(520, 470);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 12));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        mainPanel.setBackground(new Color(240, 245, 250));

        JLabel heading = new JLabel("BANKING APPLICATION", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(new Color(25, 65, 110));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Account Details"));
        formPanel.setBackground(Color.WHITE);

        nameField = new JTextField();
        accountField = new JTextField();
        initialBalanceField = new JTextField();
        amountField = new JTextField();

        formPanel.add(new JLabel("Account Holder Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Account Number:"));
        formPanel.add(accountField);
        formPanel.add(new JLabel("Initial Balance (Rs.):"));
        formPanel.add(initialBalanceField);

        JButton createButton = new JButton("Create Account");
        formPanel.add(createButton);
        formPanel.add(new JLabel(""));

        formPanel.add(new JLabel("Transaction Amount (Rs.):"));
        formPanel.add(amountField);

        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton balanceButton = new JButton("Check Balance");
        JButton detailsButton = new JButton("Account Details");
        JButton clearButton = new JButton("Clear Amount");
        JButton exitButton = new JButton("Exit");

        styleButton(createButton);
        styleButton(depositButton);
        styleButton(withdrawButton);
        styleButton(balanceButton);
        styleButton(detailsButton);
        styleButton(clearButton);
        styleButton(exitButton);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        buttonPanel.setBackground(new Color(240, 245, 250));
        buttonPanel.add(depositButton);
        buttonPanel.add(withdrawButton);
        buttonPanel.add(balanceButton);
        buttonPanel.add(detailsButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 12));
        centerPanel.setBackground(new Color(240, 245, 250));
        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        balanceLabel = new JLabel("Current Balance: Rs. 0.00");
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 15));
        balanceLabel.setForeground(new Color(20, 100, 65));

        statusLabel = new JLabel("Create an account to begin.");
        statusLabel.setForeground(Color.DARK_GRAY);

        JPanel footer = new JPanel(new GridLayout(2, 1, 4, 4));
        footer.setBackground(new Color(240, 245, 250));
        footer.add(balanceLabel);
        footer.add(statusLabel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(footer, BorderLayout.SOUTH);
        setContentPane(mainPanel);

        createButton.addActionListener(e -> createAccount());
        depositButton.addActionListener(e -> performDeposit());
        withdrawButton.addActionListener(e -> performWithdraw());
        balanceButton.addActionListener(e -> showBalance());
        detailsButton.addActionListener(e -> showDetails());
        clearButton.addActionListener(e -> amountField.setText(""));
        exitButton.addActionListener(e -> dispose());
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
    }

    private void createAccount() {
        try {
            String name = nameField.getText().trim();
            String number = accountField.getText().trim();
            String initialText = initialBalanceField.getText().trim();

            if (name.isEmpty() || number.isEmpty() || initialText.isEmpty()) {
                throw new IllegalArgumentException("Please fill in all account details.");
            }

            double initialBalance = Double.parseDouble(initialText);
            if (initialBalance < 0) {
                throw new IllegalArgumentException("Initial balance cannot be negative.");
            }

            account = new SavingsAccount(name, number, initialBalance);
            updateBalance();
            statusLabel.setText("Account created successfully.");
            JOptionPane.showMessageDialog(this, "Account created successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            showError("Please enter a valid number for the initial balance.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        }
    }

    private double readAmount() {
        if (account == null) {
            throw new IllegalStateException("Please create an account first.");
        }
        try {
            return Double.parseDouble(amountField.getText().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a valid transaction amount.");
        }
    }

    private void performDeposit() {
        try {
            account.deposit(readAmount());
            updateBalance();
            statusLabel.setText("Deposit completed successfully.");
            JOptionPane.showMessageDialog(this, "Money deposited successfully!");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            showError(ex.getMessage());
        }
    }

    private void performWithdraw() {
        try {
            account.withdraw(readAmount());
            updateBalance();
            statusLabel.setText("Withdrawal completed successfully.");
            JOptionPane.showMessageDialog(this, "Money withdrawn successfully!");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            showError(ex.getMessage());
        }
    }

    private void showBalance() {
        if (account == null) {
            showError("Please create an account first.");
            return;
        }
        updateBalance();
        JOptionPane.showMessageDialog(this,
                String.format("Available Balance: Rs. %.2f", account.getBalance()),
                "Account Balance", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showDetails() {
        if (account == null) {
            showError("Please create an account first.");
            return;
        }

        String details = "Account Holder: " + account.getAccountHolder()
                + "\nAccount Number: " + account.getAccountNumber()
                + "\nAccount Type: " + account.getAccountType()
                + String.format("\nBalance: Rs. %.2f", account.getBalance());

        JOptionPane.showMessageDialog(this, details,
                "Account Details", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateBalance() {
        if (account != null) {
            balanceLabel.setText(
                    String.format("Current Balance: Rs. %.2f", account.getBalance()));
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message,
                "Error", JOptionPane.ERROR_MESSAGE);
        statusLabel.setText(message);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BankingGUI().setVisible(true));
    }
}
