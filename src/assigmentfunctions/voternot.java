package assigmentfunctions;

import java.util.Scanner;

public class voternot {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the age");
        int age = sc.nextInt();
        voting(age);
    }
    static  void voting(int age){
        if(age>=18){
            System.out.println("you are voting");;
        }else System.out.println("you are not voting");
    }
}
