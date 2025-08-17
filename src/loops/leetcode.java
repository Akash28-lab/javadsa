package loops;

import java.util.Arrays;

public class leetcode {
    public static void main(String[] args) {
        int[] nums= {0, 2, 1, 3, 5, 4};
      // int[] ans3= buildArray(nums);
//System.out.println(Arrays.toString(ans3));
        System.out.println(Arrays.toString(buildArray(nums)));
    }
    static int[] buildArray(int[] nums) {
        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            ans[i] = nums[nums[i]];
        }
        return ans;
    }
}
