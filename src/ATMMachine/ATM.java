package ATMMachine;
import java.util.*;
public class ATM {
    float Balance;
    int PIN = 1234;
    public void checkpin(){
        System.out.print("Enter your pin: ");
        Scanner scanner = new Scanner(System.in);
        int enterpin = scanner.nextInt();
        if(enterpin == PIN){
            menu();
        }
        else{
            System.out.println("Enter the valid pin");
        }
        checkpin();
    }
    public void menu(){
        System.out.println("Enter your choice: ");
        System.out.println("1. Check A/C Balance");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Deposit Money: ");
        System.out.println("4. Exit");

        Scanner scanner = new Scanner(System.in);
        int option = scanner.nextInt();
        if(option == 1){
            checkBalance();
        }
        else if(option == 2){
            withdrawMoney();
        }
        else if(option == 3){
            depositMoney();
        }
        else if(option == 4){
            return;
        }
        else{
            System.out.println("Enter a valid choice");
        }
    }
    public void checkBalance(){
        System.out.println("Balance: " + Balance);
        menu();
    }
    public void withdrawMoney(){
        System.out.print("Enter amount to withdraw: ");
        Scanner scanner = new Scanner(System.in);
        float amount = scanner.nextFloat();
        if(amount > Balance){
            System.out.println("Insufficient Balance");
        }
        else{
            Balance = Balance - amount;
            System.out.println("Money withdrawal Succesful");
        }
        menu();
    }
    public void depositMoney(){
        System.out.println("Enter the amount: ");
        Scanner scanner = new Scanner(System.in);
        float amount = scanner.nextFloat();
        Balance = Balance + amount;
        System.out.println("Money deposited succesfully");
        menu();
    }
}
