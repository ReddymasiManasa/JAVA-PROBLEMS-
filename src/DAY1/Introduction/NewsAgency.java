package DAY1.Introduction;
import java.util.Scanner;

public class NewsAgency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        int profit = ((w*x)-(w*y)-100);

        System.out.println("profit is "+ profit);
    }
}
//w - no. of newspapers
        //x - cost per paper
        //y - production(manufacture) cost per paper
        //profit = w*x - w*y  