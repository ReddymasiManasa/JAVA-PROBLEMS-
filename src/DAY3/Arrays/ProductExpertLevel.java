package DAY3.Arrays;

import java.lang.reflect.Array;

public class ProductExpertLevel {
    public static int[] calcScore(int[] speed){
        int n = speed.length;
        int[] result = new int[n];
        for(int i=0;i<n;i++){
            result[i]=1;
            for(int j=0;j<n;j++){
                if(i==j){
                    continue;
                }
                result[i] = result[i]*speed[j];
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] speed = {1,2,3,4};
        int[] result = (calcScore(speed));
        for(int i=0;i<speed.length;i++){
            System.out.print(result[i]+" ");
        }
    }
}
