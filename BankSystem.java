import java.util.Scanner;

public class BankSystem {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        int balance = 10000;

        try{
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println(" choose option:");
            int choice = sc.nextInt();

            System.out.println("Enter amount:");
            int amount = sc.nextInt();

            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be greater than zero");
            }
        if (choice == 1){
            balance = balance + amount;
            System.out.println("Deposit successful");
            System.out.println("Updated balance:" + balance);
        }
        else if (choice == 2){
            if (amount > balance) {
                throw new ArithmeticException("Insufficient balance");
            }
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Updated balance:" + balance);
        }
        else{
            System.out.println("Invalid choice");
        }

    }
    catch (IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
    catch(ArithmeticException e){
        System.out.println(e.getMessage());
    }
    catch(Exception e){
        System.out.println("Invalid input");
    }
    finally{
        System.out.println("Thank you for using our bank system.");
    }
        sc.close();
    }
}
