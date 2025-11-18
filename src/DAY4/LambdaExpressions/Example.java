package DAY4.LambdaExpressions;
  //Lambda expression
  //writing expression in easy or minimal way
interface  Add {
    int sum(int a,int b);
    
}

//In Lambda Expression


public class Example {
    public static void main(String[] args) {
        Add obj = (a,b)->a+b;
        System.out.println(obj.sum(3, 10));
    }
}
