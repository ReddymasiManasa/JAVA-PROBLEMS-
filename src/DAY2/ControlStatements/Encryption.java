package DAY2.ControlStatements;
import java.util.Scanner;
public class Encryption {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();

        int sum=0;
        while(num>0){
            int digit = (int)(num%10);

            //0,1,4,6,8,9 are non prime no's

            if(digit == 0||digit==1||digit==4||digit==6||digit==8||digit==9){
                sum += digit;
            }
            num/=10;
        }
        System.out.println(sum);
        sc.close();
    }
}