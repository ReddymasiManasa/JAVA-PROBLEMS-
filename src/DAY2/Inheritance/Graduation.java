package DAY2.Inheritance;

import java.util.Scanner;

class Person{
    String name;
    int age;
    public Person(String name,int age){
        this.name=name;
        this.age=age;
    }
}

class Student extends Person{
    String University;
    public Student(String name, int age,String University) {
        super(name, age);
        this.University = University;
    }
}

public class Graduation extends Student {
    double year;
    public Graduation(String name,int age,String University,double year){
        super(name, age, University);
        this.year=year;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Name");
        String name = sc.next();
        sc.next();
        System.out.println("Enter the age");
        int age = sc.nextInt();
        System.out.println("Enter the University the student studies");
        String University = sc.next();
        sc.next();
        System.out.println("Enter the graduation year");
        double graduation_year = sc.nextDouble();
        Graduation gd = new Graduation(name, age, University, graduation_year);
        System.out.println("Graduate "+ name  + ", age: "+ age + ", University: "+University + ", Year of graduation: "+ graduation_year);

    }
}
