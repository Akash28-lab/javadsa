package leetcode;

import java.util.Arrays;

public class concatination_of_array {
    public static void main(String[] args) {
       int[] nums={1,2,1};
       // int ans[]=new int[2*nums.length];
        /* iterative method of cancatinating
        for (int i=0;i<nums.length;i++){
            ans[i]=nums[i];
            ans[i+nums.length]=nums[i];
        }
        System.out.println(Arrays.toString(ans));

         */
        // using utility classes

                int n = nums.length;
                int[] ans = new int[2 * n];

                System.arraycopy(nums, 0, ans, 0, n);   // copy nums → first half
                System.arraycopy(nums, 0, ans, 2, n);   // copy nums → second half
        System.out.println(Arrays.toString(ans));
            }
        }







