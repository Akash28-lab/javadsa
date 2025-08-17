package assigmentfunctions;
import  java.util.*;

public class area_curcumference {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the raduis ");
        float r=sc.nextFloat();

        raduis(r);

    }
    static void raduis(float r) {

        float pi=3.14f;
        float area=pi*r*r;
        System.out.println("the area is"+area);
        float curmuference=2*pi*r;
        System.out.println("the curmuference is"+curmuference);
    }
}
