package assigmentfunctions;

import java.util.Scanner;

public class oddnot {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter number to check odd or not");
        int a=sc.nextInt();
        oddrnot(a);
    }
    static void oddrnot(int a){
        if(a%2==0){
            System.out.println("is even"+a);
        }else {
            System.out.println("is odd"+a);
        }
        }
    }

