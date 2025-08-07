import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double balance = 0.0;
        double amount;
        boolean isRunning = true;
        
        while(isRunning) {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("What do you want : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nYour current balance is " + balance+" Rs.\n");
                    break;
                case 2:
                    System.out.print("How much amount do you want to deposit : ");
                    amount = sc.nextDouble();
                    balance += amount;
                    System.out.println("\nYour amount is successfully deposited! Thank you\n");
                    break;
                case 3:
                    System.out.print("How much amount do you want to withdraw : ");
                    amount = sc.nextDouble();
                    if(balance>=amount){
                        balance -= amount;
                        System.out.println("\nYour amount is successfully withdrawn! Thank you\n");
                    }
                    else{
                        System.out.println("\nYou can't withdraw!\nYour current balance is "+balance +" Rs.\n");
                    }
                    break;
                case 4:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Enter a valid choice");
            }
        }
    }
}