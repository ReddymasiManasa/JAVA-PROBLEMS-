package DAY1.Introduction;

import java.util.Scanner;

public class Narniapbm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the 2 digit number");
        int num = sc.nextInt();
        int fir = num/10;
        int sec = num%10;
        int sum = fir + sec;
        System.out.println(sum);
    }
}