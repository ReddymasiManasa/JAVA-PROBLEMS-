package DAY4.ExceptionHandling;

import java.util.Scanner;

class AgeNotWithinRange extends Exception{
    public AgeNotWithinRange(String message){
        super(message);
    }
}

class NameInvalidClass extends Exception{
    public NameInvalidClass(String message){
        super(message);
    }
}

class Student{
    int rollno;
    String name;
    int age;
    String course;
    public Student(int rollno,String name,int age,String course)
    throws AgeNotWithinRange,NameInvalidClass
    {
        
        if (age<15||age>21) {
            throw new AgeNotWithinRange("Age is not within the range");
        }

        if (!name.matches("[a-zA-z]+")) {
            throw new NameInvalidClass("Name is invalid");
        }

        this.rollno = rollno;
        this.name = name;
        this.age = age;
        this.course = course;
    }
    public void display(){
        System.out.println(rollno + " " + name + " " + age + " " + course);
    }
}

public class StudentEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rollno = sc.nextInt();
        String name = sc.next();
        int age = sc.nextInt();
        String course = sc.next();

        try{
            Student se = new Student(rollno, name, age, course);
            se.display();
        }catch(AgeNotWithinRange e){
            System.out.println(e.getMessage());
        }catch(NameInvalidClass e){
            System.out.println(e.getMessage());
        }
    }
}
