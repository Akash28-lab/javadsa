package loops;

import java.util.Scanner;

public class countnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number: ");
        long n = sc.nextInt();
        System.out.println("Enter number which you want to count: ");
        int found  = sc.nextInt();
        int  count =0;

      /*  while (n>0){
            int rem=n%10;
            n=n/10;
            count++;
            System.out.print(rem);*/
        while(n>0){
            long rem=n%10;
            if(rem==found){
               // int ans=rem;
                count++;
            }
            n=n/10;
        }
        System.out.println(found+" "+"is appering"+"  "+count+" "+ "times");
    }

}
