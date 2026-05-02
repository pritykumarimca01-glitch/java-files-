// package 01chapter;
import  java.util.Scanner;
public class reversenum {
    // import  java.util.Scanner;
// class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int a=sc.nextInt();
        int rev=0;
        while(a>0){
        int num=a%10;
        rev=rev*10+num;
          a=a/10;
        }
             System.out.println(rev);
         
        
    }
}
 

