package loops;
//                this program is for taking user input for multidimensional arrays
// with formal size of rows and columns for example fixed size of 3 rows and 3 colums all the elements to be entered or else zero should be entered
import java.util.Arrays;
import java.util.Scanner;

//public class matrix {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        // Step 1: Take row and column size
//        System.out.print("Enter number of rows: ");
//        int rows = sc.nextInt();
//
//        System.out.print("Enter number of columns: ");
//        int cols = sc.nextInt();
//
//        // Step 2: Create 2D array with user-defined size
//        int[][] arr = new int[rows][cols];
//
//        // Step 3: Take array input
//        System.out.println("Enter the elements of the array:");
//        for (int i = 0; i < rows; i++) {
//            for (int j = 0; j < cols; j++) {
//                arr[i][j] = sc.nextInt();
//            }
//        }
//
//        // Step 4: Print array
//        System.out.println("The matrix is:");
//        for (int[] row : arr) {
//            System.out.println(Arrays.toString(row));
//        }
//    }
//}
//





// this is updated programs of matrix to take input of only rows by space and columns will be automatically taken by
// this array type is called as jagged array

import java.util.*;

public class matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Ask for rows
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        sc.nextLine(); // Clear newline

        // Step 2: Create jagged array
        int[][] arr = new int[rows][];

        // Step 3: Take input for each row
        for (int i = 0; i < rows; i++) {
            System.out.println("Enter elements for row " + (i + 1) + " separated by space:");
            String line = sc.nextLine().trim();

            // Split the row by spaces
            String[] parts = line.split("\\s+");
            arr[i] = new int[parts.length];

            // Convert to integers
            for (int j = 0; j < parts.length; j++) {
                arr[i][j] = Integer.parseInt(parts[j]);
            }
        }

        // Step 4: Print the jagged array
        System.out.println("The matrix is:");
        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }
}
