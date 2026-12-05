
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int balance = 10000;
        int pin = 1234;

        System.out.println("===== ATM SYSTEM =====");

        System.out.print("Enter your PIN: ");
        int enteredPin = input.nextInt();

        if (enteredPin == pin) {

            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw Cash");

            System.out.print("Choose an option: ");
            int choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Your Balance: Rs. " + balance);
            }
            else if (choice == 2) {

                System.out.print("Enter withdrawal amount: ");
                int amount = input.nextInt();

                if (amount > 0 && amount <= balance) {
                    balance = balance - amount;

                    System.out.println("Cash withdrawn successfully!");
                    System.out.println("Remaining Balance: Rs. " + balance);
                }
                else {
                    System.out.println("Insufficient balance!");
                }
            }
            else {
                System.out.println("Invalid option!");
            }

        } else {
            System.out.println("Incorrect PIN!");
        }

        input.close();
    }
}
