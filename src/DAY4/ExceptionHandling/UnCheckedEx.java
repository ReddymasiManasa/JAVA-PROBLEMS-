package DAY4.ExceptionHandling;
//Unchecked Exception
//1.Arithmatic Exception
//2. ArrayIndexOutOfBoundsException
//3. NullPOinterException
public class UnCheckedEx {
    public static void main(String[] args) {
        int a[] = {1,2,3,4,5};
        try{
            System.out.println(a[5]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("No boundary check\n" +e);
        }
        finally{
            System.out.println("Finally block Executed");
        }
    }
}
