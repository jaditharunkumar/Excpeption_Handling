import java.util.Scanner;
public class ATM {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int balance = 5000;

        try{
            System.out.println("Enter withdrawal amount:");
            int amount = sc.nextInt();

            if(amount > balance) {

                throw new ArithmeticException("Insufficient balance");

            }
            balance = balance - amount;
            System.out.println(" Transaction successful.");

            System.out.println("Remaining balance:" + balance );

      
        }
        catch (ArithmeticException e) {
    System.out.println(e.getMessage());
        }
        catch(Exception e){
            System.out.println("Invalid input. Please enter a valid amount.");
        }
        finally{
            System.out.println("Thank you for using our ATM.");
        }

        sc.close();
    }
}
