import java.util.Scanner;
public class ATM {
 private double balance;
 private String pin;
 public ATM(double balance, String pin) {
 this.balance = balance;
 this.pin = pin;
 }
 public void checkBalance() {
 System.out.println("Current Balance: " + balance);
 }
 public void deposit(double amount) {
 if (amount > 0) {
 balance += amount;
 System.out.println("Deposited: " + amount);
 } else {
 System.out.println("Invalid deposit amount.");
 }
}
public void withdraw(double amount) {
 if (amount <= balance && amount > 0) {
 balance -= amount;
 System.out.println("Withdrawn: " + amount);
 } else {
 System.out.println("Insufficient funds or invalid amount.");
 }

}
public void changePin(String newPin) {
 pin = newPin;
 System.out.println("PIN changed successfully.");
 }
 public boolean validatePin(String enteredPin) {
 return pin.equals(enteredPin);
 }
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 ATM atm = new ATM(5000, "1234"); // Initial balance and PIN
 String enteredPin;
 boolean loggedIn = false;
 while (!loggedIn) {
 System.out.print("Enter PIN: ");
 enteredPin = scanner.nextLine();
 if (atm.validatePin(enteredPin)) {
 loggedIn = true;
 System.out.println("Login successful.");
 } else {
 System.out.println("Invalid PIN. Try again.");
 }
}
int choice;
 do {
 System.out.println("\nATM Menu:");
 System.out.println("1. Check Balance");
 System.out.println("2. Deposit");
 System.out.println("3. Withdraw");
 System.out.println("4. Change PIN");
 System.out.println("5. Exit");
 System.out.print("Enter your choice: ");
 choice = scanner.nextInt();
 switch (choice) {
 case 1:
 atm.checkBalance();
 break;
 case 2:
 System.out.print("Enter deposit amount: ");
 double depositAmount = scanner.nextDouble();
 atm.deposit(depositAmount);
 break;
 case 3:
 System.out.print("Enter withdraw amount: ");
 double withdrawAmount = scanner.nextDouble();
 atm.withdraw(withdrawAmount);
 break;
 case 4:

System.out.print("Enter new PIN: ");
 String newPin = scanner.next();
 atm.changePin(newPin);
 break;
 case 5:
 System.out.println("Exiting... Thank you for using ATM.");
 break;
 default:
 System.out.println("Invalid choice. Please try again.");
 }
 } while (choice != 5);
 scanner.close();
 }
}