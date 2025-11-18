package DAY4.CollectionsAndFrameWorks;

import java.util.*;
public class IncreasinSeqOfNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.println("Entre N");
        int N = sc.nextInt();
        int prev = Integer.MIN_VALUE;
        System.out.println("Entre "+N+" integers");
        for(int i=0;i<N;i++){
            int num = sc.nextInt();
            if(num>prev){
                list.add(num);
                prev = num;
            }
        }
        System.out.println(list);
        sc.close();
    }
}
