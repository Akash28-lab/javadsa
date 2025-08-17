package assigmentfunctions;

import java.util.ArrayList;
import java.util.Scanner;

public class primerange {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number from 1 to 100");
        int n=sc.nextInt();
        System.out.println("Enter the number till ");
        int m=sc.nextInt();
        ArrayList<Integer> list2=getPrimes(n,m);
        System.out.println("Prime numbers in list are from:"+n+"  "+m+"  ");
        System.out.println(list2);
    }
    static boolean isprime(int n){
        if(n<=1){
            return false;

        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    static ArrayList<Integer> getPrimes(int start,int end){
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=start;i<=end;i++){
            if(isprime(i)){
                list.add(i);
            }
        }
        return list;

    }
}
