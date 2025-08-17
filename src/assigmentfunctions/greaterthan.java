package assigmentfunctions;

import java.util.Scanner;

public class greaterthan {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the 1stnumber");int a =sc.nextInt();
        System.out.println("enter the 2ndnumber");int b =sc.nextInt();
        System.out.println("enter the 3rdnumber");
        int c =sc.nextInt();

        max(a,b,c);
    }

    static void  max(int a,int b,int c){
        if (a>b&&a>c){
            System.out.println("The maximum number is "+a);
        } else if (b>a && b>c) {
            System.out.println("The maximum number is "+b);
        }else {
            System.out.println("The maximum number is " + c);
        }
    }

}
