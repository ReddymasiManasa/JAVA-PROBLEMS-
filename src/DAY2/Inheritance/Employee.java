package DAY2.Inheritance;

import java.util.Scanner;

class EmployeeDetails{
    public int empid;
    float salary;
    EmployeeDetails(int empid,float salary){
        this.empid = empid;
        this.salary=salary;
    }
}

class Emplevel extends EmployeeDetails{
    Emplevel(int empid,float salary){
        super(empid, salary);
    }
public int getLevel(){
    if(salary>1000){
        return 1;
    }else{
        return 2;
    }
    }
    public void display(){
        System.out.println("Employee id "+ empid );
        System.out.println("Salary is " + salary);
        System.out.println("level is " + getLevel());
    }
}



public class Employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter empid and salary");
        int empid = sc.nextInt();
        float salary = sc.nextFloat();
        Emplevel emp = new Emplevel(empid, salary);
        emp.display();

    }
}
