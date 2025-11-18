package DAY1.ControlStatements;
import java.util.Scanner;
public class KaprekerNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        long sq = n*n;
        String s = Long.toString(sq);

        boolean kp = false;

        for(int i=1;i<s.length();i++){
            long left = Long.parseLong(s.substring(0, i));
            long right = Long.parseLong(s.substring(i));
            if(left!=0&&right!=0){
                if(left+right==n){
                    kp=true;
                    break;
                }
            }
        }
        if(kp){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
        sc.close();
    }
}