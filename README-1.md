# Banking Application Using OOP and GUI in Java

## Project Overview
This is a simple desktop Banking Application built with Java Swing. It uses a graphical
user interface (GUI) to perform basic banking operations.

## Features
- Create a savings account
- Deposit money
- Withdraw money
- Check current balance
- Display account details
- Validate invalid amounts and insufficient balance
- Clear the transaction amount field
- Exit the application

## OOP Concepts Used
1. **Class and Object:** `Account`, `SavingsAccount`, and `BankingGUI` are classes. The application creates account objects.
2. **Encapsulation:** Account holder name and account number are private and accessed using getter methods.
3. **Inheritance:** `SavingsAccount` extends the abstract `Account` class.
4. **Abstraction:** `Account` is abstract and declares the abstract method `getAccountType()`.
5. **Polymorphism:** `SavingsAccount` overrides `getAccountType()`, and an `Account` reference can hold a `SavingsAccount` object.
6. **Constructor:** Constructors initialize account information.
7. **Method Overriding:** `getAccountType()` is implemented in `SavingsAccount`.

## GUI Technology
- Java Swing (`JFrame`, `JPanel`, `JLabel`, `JTextField`, `JButton`, `JOptionPane`)
- AWT layout managers and colors

## Requirements
- JDK 8 or later
- Any Java IDE (such as NetBeans, Eclipse, or IntelliJ IDEA), or a terminal

## How to Run
1. Save the source file as `BankingGUI.java`.
2. Open a terminal in the folder containing the file.
3. Compile:

   ```bash
   javac BankingGUI.java
   ```

4. Run:

   ```bash
   java BankingGUI
   ```

## How to Use
1. Enter the account holder name, account number, and initial balance.
2. Click **Create Account**.
3. Enter a transaction amount.
4. Click **Deposit** or **Withdraw** to perform a transaction.
5. Click **Check Balance** to see the available balance.
6. Click **Account Details** to view account information.
7. Click **Exit** to close the application.

## Project Structure
```text
BankingGUI.java
README.md
```

## Limitations
This is an educational demonstration. Account data is held in memory only and is lost
when the application closes. It does not connect to a real bank or database and is not
suitable for real financial transactions. Do not enter real banking credentials.
