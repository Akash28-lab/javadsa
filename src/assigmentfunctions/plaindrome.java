import java.util.Scanner;

public class plaindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        pal(n);

    }



    static void pal(int n){
        int orignial=n;
        int count=0;
        int palin=0;
        while (n>0){
            int res=n%10;
            palin=palin*10+res;
            n=n/10;
            count++;
        }
            if(palin==orignial){
                System.out.println(orignial+" palindrome");
            }else{
                System.out.println(orignial+" not palindrome");
            }

    }
}
