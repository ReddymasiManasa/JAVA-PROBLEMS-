package DAY1.Introduction;
import java.util.Scanner;
public class CricketStadium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = sc.nextInt();
        int breadth = sc.nextInt();

        int ropelength = 2*(length+breadth);
        int area = length*breadth;
        System.out.println(ropelength);
        System.out.println(area);
    }
}