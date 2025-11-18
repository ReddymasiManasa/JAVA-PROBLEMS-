package DAY2.Classes_and_objects;
import java.util.Scanner;
class Student{
    int rollno;
    int mark1,mark2,mark3;
    public Student(int rollno,int mark1,int mark2,int mark3){
        this.rollno = rollno;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }
    public int totalMarks(){
        return mark1+mark2+mark3;
    }
}

public class StudentMarksCalc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student arr[] = new Student[n];  //class type array
        //int[] ar = new int[n];  integer type array

    }
}
