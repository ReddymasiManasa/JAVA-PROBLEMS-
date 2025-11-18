package DAY2.ControlStatements;
import java.util.Scanner;
public class SuperQuizBee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int reg = sc.nextInt();
        if(reg<10){
            System.out.println("Enter the reg > 10");
            int num = sc.nextInt();
        }
        int l = reg%10;
        while(reg>10){
            reg/=10;
        }
        int diff = Math.abs(reg - l);
        System.out.println("The value is " + diff);
        sc.close();
    }
}