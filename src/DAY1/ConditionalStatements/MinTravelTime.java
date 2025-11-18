package DAY1.ConditionalStatements;

import java.util.Scanner;
//Time taken for stairs
//45 degree inclination
//length of stairs = sqrt(2)*N
//by puthagoran's theorem Hypotenuous = srt(N^2+N^2) = N*sqrt(2)
//velocity = V1 m/s

//Time_Stairs = sqrt(2)*N/V1
//Elevator = 2N/V2      (goes up and down(2N))


public class MinTravelTime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        int V1 = sc.nextInt();  //velocity of stairs
        int V2 = sc.nextInt();  //velocity of elevator
        double stairs_time = (Math.sqrt(2)*N)/V1;
        double elevator_time = (2*N)/V2;

        if(elevator_time<=stairs_time){
            System.out.println("Elevator");
        }else{
            System.out.println("Stairs");
        }
        sc.close();
    }
}
