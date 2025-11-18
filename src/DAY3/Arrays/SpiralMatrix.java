package DAY3.Arrays;

import java.util.Scanner;

public class SpiralMatrix {
    public static void spiral(int[][] arr,int m , int n){
        int top = 0;
        int bottom = m-1;
        int left = 0;
        int right = n-1;
        while(top<=bottom && left <=right){
            for(int i = left;i<=right;i++){
                System.out.print(arr[top][i] + " ");
            }
            top++;
            for(int i=top;i<=bottom;i++){
                System.out.print(arr[i][right] + " ");
            }
            right--;
            if (top<=bottom) {
                for(int i=right;i>=left;i--){
                System.out.print(arr[bottom][i] + " ");
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] arr = new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("The og matrix is");
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        spiral(arr, m, n);
        sc.close();
    }
}



/*Spiral matrix
    1 2 3 4
    5 6 7 8
    9 10 11 12
    output : 1,2,3,4,8,12,11,10,9,5,6,7
 */