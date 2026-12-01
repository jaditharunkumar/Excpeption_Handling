

public class Test {
    
 public static void main(String[] args) {
    try{
      int a = 10;
    int b = 5;
    int c = a/b; // This will throw ArithmeticException: / by zero
    System.out.println(c);
    
    } 
    finally{
      System.out.println("Program ended");
    }
 }
}
