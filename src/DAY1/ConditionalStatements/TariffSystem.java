package DAY1.ConditionalStatements;

import java.util.Scanner;

public class TariffSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of liters consumed");
        double lit = sc.nextDouble();
        double price=0;
        if(lit<=100){
            price = (2*lit);
        }
        else if(lit<=500){
            price=(100*2)+((lit-100)*1.5);
        }else{
            price = (100*2)+(400*1.5)+((lit-500)*1);
        }
        System.out.println("Total water bill = "+price);
        sc.close();
    }
    
}
