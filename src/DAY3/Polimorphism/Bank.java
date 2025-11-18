package DAY3.Polimorphism;

import java.util.Scanner;

public class Bank {
    public static double getIntrestRate(String type , double amt){
        if(type.equalsIgnoreCase("Savings")){
            return amt*0.04;
        }
        else if(type.equalsIgnoreCase("FixedDeposit")){
            return amt*0.06;
        }
        else if(type.equalsIgnoreCase("ReccuringDeposit")){
            return amt*0.05;
        }
        else{
            return 0.0;
        }
    }
    public double getIntrestRate(int code , double amt){
        if(code==1){
            return amt*0.04;
        }
        else if(code==2){
            return amt*0.06;
        }
        else if(code==3){
            return amt*0.05;
        }
        else{
            return 0.0;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String acctype = sc.next();
        double amt = sc.nextDouble();
        Bank bank = new Bank();
        double interest= Bank.getIntrestRate(acctype,amt);
        System.out.println("InterestL: "+ interest);
    }
}