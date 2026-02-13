import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner scanner = new Scanner(System.in);
    static double balance = 0;
    static String name;
    static int accountNumber;
    public static void main(String[] args) {
        // Declaration
        int choice;

        boolean isRunning = true;

        while (isRunning){
            System.out.println("******************************");
            System.out.println("Banking System");
            System.out.println("******************************");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Details");
            System.out.println("6. Exit");
            System.out.println("******************************");
            System.out.print("Enter choice (1 - 6): ");
            choice = scanner.nextInt();

            if (choice == 1) {
                createAccount();
            } else if (choice == 2) {
                balance += deposit();
            } else if (choice == 3) {
                balance -= withDraw(balance);
            } else if (choice == 4) {
                checkBalance(balance);
            } else if (choice == 5) {
                displayDetails(name, accountNumber, balance);
            } else if (choice > 6){
                System.out.println("PLEASE enter choice from 1 - 6");
            }
            else {
                isRunning = false;
            }
        }

    }
    static void createAccount(){
        System.out.println("******************************");
        System.out.print("Enter your name: ");
        name = scanner.next();
        System.out.print("Enter your account number: ");
        accountNumber = scanner.nextInt();
        System.out.print("Enter initial amount: ");
        balance = scanner.nextDouble();

        if((accountNumber > 0) && (balance > 0)){
            System.out.println("You have successfully created an account");
        }else{
            System.out.println("Please ensure all details entered are correct. INITIAL DEPOSIT MUST BE GREATER THAN ZERO.");
        }

    }
    static double deposit(){
        double depositAmount;
        System.out.println("DEPOSIT");
        System.out.print("Enter amount you would like to deposit: R ");
        depositAmount = scanner.nextDouble();
        if (depositAmount < 0){
            System.out.println("Deposit amount must be greater than 0");
            return 0;
        }
        else{
            System.out.println("You have successfully deposited");
            return depositAmount;
        }

    }
    static double withDraw(double balance){
        double withdrawAmount;
        System.out.println("******************************");
        System.out.println("WITHDRAW");
        System.out.print("Enter amount you would like to withdraw R: ");
        withdrawAmount = scanner.nextDouble();

        if (balance < withdrawAmount){
            balance -= withdrawAmount;
            System.out.println("You have successfully withdrawn an amount of R:" + withdrawAmount);
            System.out.println("You have insufficient funds.");
            return 0;
        }else if(withdrawAmount < 0) {
            System.out.println("Withdraw amount must be greater than 0");
            return 0;
        }else{
            return withdrawAmount;
        }
    }
    static double checkBalance(double balance){
        System.out.println("******************************");
        System.out.println("BALANCE");
        System.out.println("Your current balance is R: " + balance);
        return balance;
    }
    static void displayDetails(String name, int accountNumber, double balance){
        System.out.println("******************************");
        System.out.println("ACCOUNT DETAILS");
        System.out.println("Your name is: " +  name);
        System.out.println("Your account number is: " + accountNumber);
        System.out.println("Your current balance is R: " + balance);
    }
}