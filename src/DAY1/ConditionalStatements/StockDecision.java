package DAY1.ConditionalStatements;

import java.util.Scanner;

public class StockDecision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

    float prevPrice = sc.nextFloat();
    float currPrice = sc.nextFloat();
    float percentage = ((currPrice - prevPrice)/prevPrice)*100;
    if(percentage>10){
        System.out.println("Buy");
    }else if(percentage>=-5 && percentage<=10){
        System.out.println("Hold");
    }else{
        System.out.println("Sell");
    }
    }
}