package DAY2.Classes_and_objects;

import java.util.Scanner;

public class EmpData {

        private String name;
        private double salary;

        public void setName(String name){
            this.name = name;
        }
        public void setSalary(double salary){
            this.salary = salary;
        }
        public String getName(){
            return name;
        }
        public double getSalary(){
            return salary;
        }
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            double salary = sc.nextDouble();
            double newSalary = sc.nextDouble();

            EmpData emp= new EmpData();

        
    }
}
