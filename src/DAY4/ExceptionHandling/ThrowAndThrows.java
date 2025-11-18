package DAY4.ExceptionHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;

//Throw
//To manually throw an excception
//Throws
//used to throw an exceptio to a function to an entire method
public class ThrowAndThrows {

public static void readFile() throws FileNotFoundException{
    FileReader fr = new FileReader("Note.txt");
}

    public static void main(String[] args) throws ArithmeticException {
        int age = 19;
        int sum = age/0;
        /*if(age<18){
            throw new ArithmeticException("\nNot eligible");
        }
        System.out.println("You are eligible");*/

    }
}
