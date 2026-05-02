public class ExceptionExample {
    // public static void main(String[] args) {
    //     int a=10,b=0,c;
    //     // String name="prity";
    //     try{
    //         c=a/b;
    //         System.out.println(c);
    //     }
    //     catch( ArithmeticException e)
    //     {
    //          System.out.println("this is not valid");
    //     }
    //     finally{
    //         System.out.println("this is not valid");
    //     }
    
    // }
//     public class ExceptionExample {

//     public static void main(String[] args) {
//         int a = 10, b = 0, c;

//         try {
//             c = a / b;
//             System.out.println(c);
//         } 
//         catch (ArithmeticException e) {
//             System.out.println("Cannot divide by zero");
//         } 
//         finally {
//             System.out.println("Finally block always executes");
//         }
//     }
// }
// public class ExceptionExample {

    public static void main(String[] args) {
        int a = 10, b = 0, c;

        try {
            c = a / b;
            System.out.println(c);
        } 
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        } 
        finally {
            System.out.println("Finally block always executes");
        }
    }
}
    

