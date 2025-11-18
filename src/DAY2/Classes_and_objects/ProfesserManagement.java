package DAY2.Classes_and_objects;

import java.util.Scanner;
class Professer{
    public int id;
    public String name;
    public int salary;
    Professer(){

    }
    Professer(int id,String name,int salary){       //constructor takes access specifier as class
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void display(){
        System.out.println(id+" "+name+ " "+salary);
    }
}
public class ProfesserManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of professors");
        int N = sc.nextInt();
        sc.nextLine();
        Professer[] p = new Professer[N];
        for(int i=0;i<N;i++){
            int id = sc.nextInt();
            String name = sc.next();
            int salary = sc.nextInt();
            p[i]=new Professer(id,name,salary);
        }
        for(int i=0;i<N;i++){
            if(p[i].salary>20000){
                p[i].display();
            }
        }
        sc.close();
    }
}