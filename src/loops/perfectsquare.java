package loops;

import java.util.Scanner;

public class perfectsquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        boolean isperfect=true;
        while(num<=1){
            isperfect=false;
        }
        int sqrt=(int) Math.sqrt(num);
        if(num==sqrt*sqrt){
            if (isperfect==true){
                System.out.println("prime number");
            }
        }
        System.out.println("not prime number");
    }
}
