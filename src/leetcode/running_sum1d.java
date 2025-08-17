package leetcode;

import java.util.Arrays;

public class running_sum1d {
    public static void main(String[] args) {
        int[] nums={1,2,3,4};
        int [] runningsum=new int[nums.length];
        runningsum[0]=nums[0];
        for (int i=1;i<nums.length;i++){
          // for (int j=0+i+1;j<nums.length;j++){
                runningsum[i]=runningsum[i-1]+nums[i];

           //}
        }System.out.println(Arrays.toString(runningsum));
    }
}
