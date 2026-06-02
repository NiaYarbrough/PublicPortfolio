import java.util.Scanner;

public class BankingProgram {

    static Scanner scanner = new Scanner(System.in); // Put scanner before main method and make it static because other static methods are using it

    public static void main (String[] args) {

        // Declare Variables

        double balance = 0;
        boolean isRunning = true;
        int choice;


        /* 
         
        // SECRET LOGIN PIN SYSTEM
        int secretPin = 1234; // You can change the secretPin to any random numbers here! :D
        int pinAttempts = 3;
        boolean authenticated = false;

        System.out.println("\n=================================\n");
        System.out.println("  WELCOME TO JAVA NATIONAL BANK!   ");
        System.out.println("\n=================================\n");

        while(pinAttempts > 0 && !authenticated) {

            System.out.printf("Enter your 4-digit PIN " + pinAttempts + " attempts left: ");

            // Accidental Letters (Input Validation)
            if(!scanner.hasNextInt()){

                System.out.println("\n[ERROR] Invalid input. PIN must be numbers.\n");
                scanner.nextLine(); // Clears bad inputs
                pinAttempts--;
                continue;

            }

            int enteredPin = scanner.nextInt();
            scanner.nextLine(); // Stops the buffer after reading the int

            if(enteredPin == secretPin){

                authenticated = true;
                System.out.println("\n[SUCCESS] Access Granted. Welcome back!");

            }

            else{

                pinAttempts--;
                if (pinAttempts > 0){

                    System.out.println("\n[ERROR] Incorrect PIN. Please try again.\n");

                }

            }

        }
        // Security Check: If they run out of attempts, force quit the program
        if(!authenticated) {

            System.out.println("\n[ALERT] Too many incorrect attempts. Account locked.\n");
            System.out.println("Thank you for using our services. Goodbye!");
            scanner.close();
            return; // This exits the main method immediately, stopping the program

        }

       */



        // Display Menu

        while(isRunning){

            System.out.println("\n=================================");
            System.out.println("         SELECT AN OPTION         ");
            System.out.println("=================================");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("=================================");
            // Get and process user's choice

            System.out.print("\nEnter your choice (1-4): ");

            if (!scanner.hasNextInt()){

                System.out.println("\n[ERROR] Invalid input. Please enter a number between 1-4.");
                scanner.nextLine();
                pauseScreen();
                continue; // Restart the loop

            }

            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice < 1 || choice > 4) {

                System.out.println("\n[ERROR] Invalid choice. Please choose between 1-4.");
                pauseScreen();
                continue; // Restarts the loop


            }

            switch(choice){
                case 1 -> {

                    showBalance(balance);
                    pauseScreen();
                }
                case 2 -> balance = balance + deposit(); // deposit() going to return a valid amount user puts in (+=)
                case 3 -> balance = balance - withdraw(balance); // (-=)
                case 4 -> isRunning = false;
                default -> {

                    System.out.println("\n[ERROR] Invalid choice. Please choose between 1-4.");
                    pauseScreen();
                }
            }

        }

        // Exit Message

        System.out.println("=================================\n");
        System.out.println("Thank you! Have a nice day!");
        System.out.println(" ");
        System.out.println("=================================");

        scanner.close();

    }



    // Show Balance

    static void showBalance(double balance){
        System.out.println("=================================\n");
        System.out.printf("You currently have $%.2f.\n", balance); // f = floating point number || % = variable's value placed there
    }

    // Deposit()

    static double deposit(){

        double amount;

        System.out.print("\nEnter an amount to be deposited: ");

        if(!scanner.hasNextDouble()){

            System.out.println("\n[ERROR] Please enter a valid number.");
            scanner.nextLine();
            pauseScreen();
            return 0;

        }


        amount = scanner.nextDouble();
        scanner.nextLine();


        if(amount <= 0){

            System.out.println("\nDeposit amount must be greater than zero. Please enter a positive number.");
            pauseScreen();
            return 0;
        }

        else{

            System.out.printf("\nSuccessfully deposited: $%.2f\n", amount);
            return amount;
        }

    }

    // Withdraw()

    static double withdraw(double balance){

        double amount;

        System.out.print("\nEnter amount to be withdrawn: ");

        if(!scanner.hasNextDouble()){

            System.out.println("\n[ERROR] Please enter a valid number.");
            scanner.nextLine();
            pauseScreen();
            return 0;

        }

        amount = scanner.nextDouble();
        scanner.nextLine();


        if(amount > balance){
            System.out.println("\nInsufficient funds for this withdrawal.");
            pauseScreen();
            return 0;

        }
        else if(amount <= 0){

            System.out.println("\n[ERROR] Amount must be greater than zero.");
            pauseScreen();
            return 0;

        }

        System.out.printf("Successfully withdrew: $%.2f\n", amount);
        return amount;

    }



    static void pauseScreen() {

        System.out.print("\nPlease press Enter to return to the main menu...");
        scanner.nextLine(); // Waits silently for the user to press Enter

    }

}