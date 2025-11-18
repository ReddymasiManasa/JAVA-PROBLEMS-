package DAY2.ControlStatements;


import java.util.Scanner;

class BankAccount{
        private String accHolderName ;
        private double balance;

        public BankAccount(String accHolderName,double balance){
            this.accHolderName=accHolderName;
            this.balance=balance;
        }
        //getters and setters
        //NAME
        public String getAccountHolderName(){
            return accHolderName;
        }
        public void setAccHolderName(String accHolder){
            this.accHolderName = accHolder;
        }
        //getters and setters for balance
        public double getBalance(){
            return balance;
        }
        public void setBalance(double bal){
            this.balance = bal;
        }
        //functions for balance
        public void withdraw(double amt){
            if(amt>0&&amt<=balance){
                balance=balance-amt;
            }
            System.out.println("balance is "+balance);
        }
        public void deposit(double amt){
            if(amt>0){
                balance+=amt;
            }
            System.out.println("balance is "+balance);
        }
    }


public class BankManagement {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name , initial balance and amount for operation");
        String name = sc.nextLine();
        double initialBalance = sc.nextDouble();
        sc.nextLine();

        double amt = sc.nextDouble();
        BankAccount bk = new BankAccount(name,initialBalance);

        System.out.println("Enter 0 for deposit and 1 for withdraw ");
        int op = sc.nextInt();
        if(op==0){
            bk.deposit(amt);
        }
        if(op==1){
            bk.withdraw(amt);
        }
        sc.close();
    }
}