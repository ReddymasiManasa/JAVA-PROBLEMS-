package DAY3.AbstractClassesAndInterfaces;

import java.util.Scanner;

class CurrentBill{
    public double amount(){
        return 0.0;
    }
}
class Fan extends CurrentBill{
    public double watts;
    public double hours;
    Fan(double watts , double hours){
        this.watts = watts;
        this.hours = hours;
    }
    @Override
    public double amount(){
        double units = (watts*hours)/1000;   //kiloWattHours
        return units*1.5;
    }
}

class Light extends CurrentBill{
    public double watts;
    public double hours;
    Light(double watts , double hours){
        this.watts = watts;
        this.hours = hours;
    }
    @Override
    public double amount(){
        double units = (watts*hours)/1000;   //kiloWattHours
        return units*1.5;
    }
}

class TV extends CurrentBill{
    public double watts;
    public double hours;
    TV(double watts , double hours){
        this.watts = watts;
        this.hours = hours;
    }
    @Override
    public double amount(){
        double units = (watts*hours)/1000;   //kiloWattHours
        return units*1.5;
    }
}

public class CurrentBillproblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter watts and hours for the fan");
        double fwatts = sc.nextDouble();  //fan watts
        double fhours  =sc.nextDouble();
        System.out.println("Enter watts and hours for the light");
        double lwatts = sc.nextDouble();  //light watts
        double lhours  =sc.nextDouble();
        System.out.println("Enter watts and hours for the TV");
        double twatts = sc.nextDouble();  //TV watts
        double thours  =sc.nextDouble();
        Fan f = new Fan(fwatts, fhours);
        Light l =new Light(lwatts,lhours);
        TV t = new TV(twatts, thours);
        double total = f.amount()+l.amount()+t.amount();
        System.out.println("The total bill is: "+total);
        sc.close();
    }
}
