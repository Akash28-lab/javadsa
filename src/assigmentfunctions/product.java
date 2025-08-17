package assigmentfunctions;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class product {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int a=sc.nextInt();
        System.out.println("enter the number");
        int b=sc.nextInt();
        int ans=product(a,b);
    }
    static  int product(int a,int b){
        int asn=a*b;
        System.out.println("the answer is"+asn);
        return asn;

    }
}
