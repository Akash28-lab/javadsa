package assigmentfunctions;

import java.util.Scanner;

public class FACTORIAL {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number ");
        long n=input.nextInt();
        System.out.println(factorial(n));

    }
    static long factorial(long n){

        if (n==0||n==1){
            return 1;
        }else {
            return n*factorial(n-1);
        }

    }
}
