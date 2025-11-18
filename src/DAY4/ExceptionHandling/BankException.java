package DAY4.ExceptionHandling;

import java.util.Scanner;

public class BankException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int amt ;
        while(true){
            System.out.println("Enter the amt to deposit");
            String input = sc.next();
            try{
                amt = Integer.parseInt(input);
                break;
            }catch(NumberFormatException e){
                System.out.println("Invalid Input try again");
            }
        }
        System.out.println("Success Deposit");

    }
}
