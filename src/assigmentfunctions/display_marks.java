package assigmentfunctions;

import java.util.Scanner;

public class display_marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks:");
        int m = sc.nextInt();

        int category;
        if (m >= 91 && m <= 100) category = 1;
        else if (m >= 81) category = 2;
        else if (m >= 71) category = 3;
        else if (m >= 61) category = 4;
        else if (m >= 45) category = 5;
        else if (m >= 0) category = 6;
        else category = -1; // invalid

        display(category);
    }

    static void display(int category) {
        switch (category) {
            case 1: System.out.println("aa"); break;
            case 2: System.out.println("bb"); break;
            case 3: System.out.println("cc"); break;
            case 4: System.out.println("dd"); break;
            case 5: System.out.println("ee"); break;
            case 6: System.out.println("ff"); break;
            default: System.out.println("error");
        }
    }
}
