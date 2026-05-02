// package 01chapter

import  java.util.Scanner;
public class condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int a=sc.nextInt();
        if(a>18){
            System.out.println( "eligible for vote");
        }
        else{
            System.out.println( "not eligible by vote:");
        }
        // System.out.println( a);
    }
}
    


