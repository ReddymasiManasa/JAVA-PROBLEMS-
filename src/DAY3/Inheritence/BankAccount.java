package DAY3.Inheritence;

import java.util.Scanner;

class Account{
    protected int accountid;
    protected String holderName;
    protected double balance;

    public Account(int accountid,String holderName,double balance){
        if(accountid>=100&&accountid<=999){
            this.accountid=accountid;
        }else{
            this.accountid=-1;
        }
        this.holderName = holderName;

        if(balance>=0){
            this.balance = balance;
        }else{
            this.balance=0;
        }
    }
    public void setAccountBalance(double balance){
        if(balance>0){
            this.balance=balance;
        }else{
            this.balance=0;
        }
        System.out.println((int)this.balance);
    }

    public double credit(double amt){
        balance+=amt;
        return balance;
    }

    public void printDetails(){
        System.out.println(accountid + " "+holderName+" " + (int)balance);
    }

}

class  VIPAccount extends Account {
    public VIPAccount(int accountid,String holderName,double balance){
        super(accountid, holderName, balance);
    }
    @Override
        public void setAccountBalance(double balance){
                if(balance>=-10000){
                    this.balance=balance;
                }else{
                    this.balance=-10000;
                }
                System.out.println("The balance can be negative but no less than -10000");
            }
            
    
}


public class BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        String name = sc.next();
        double balance = sc.nextDouble();
        double CreditedAmt = sc.nextDouble();
        double negetiveBalance = sc.nextDouble();

        //Instance of base class

        Account acc = new Account(id, name, balance);
        acc.printDetails();
        //crediting amt
        double newBal = acc.credit(CreditedAmt);
        System.out.println((int)newBal);

        acc.setAccountBalance(newBal);

        VIPAccount vip  = new VIPAccount(id, name, balance);
        vip.setAccountBalance(negetiveBalance);
        sc.close();

    }
}
