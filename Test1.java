/* 

public class Test1 {
    
    public static void main(String[] args){
        try{
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]); // This will throw ArrayIndexOutOfBoundsException

        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid index");
        }
        finally{
            System.out.println("Program ended");
        }
    }
}
*/

public class Test1 {
    public static void main(String[] args) {
        try {
            int arr[] = new int[3];
            arr[5] = 10;   // Array exception
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Error");
        }
    }
}