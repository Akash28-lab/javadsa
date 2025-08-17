package loops;

import java.util.Scanner;

public class easyodd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check even or odd :");
        int n = sc.nextInt();
        if(n%2==0){
            System.out.println("Even ");
        }else {
            System.out.println("Odd ");
        }
    }
}