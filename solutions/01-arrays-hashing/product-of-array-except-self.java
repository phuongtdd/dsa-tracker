import java.util.*;
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] L_R = new int[n];
        int[] R_L = new int[n];
        int[] res = new int[n];
        L_R[0] = 1;
        R_L[n-1] = 1;
        for(int i=1; i<n; i++){
            L_R[i] = L_R[i-1] * nums[i-1];
            R_L[n-i-1] = R_L[n-i] * nums[n-i];
        }
        for(int i=0; i<n; i++){
            res[i] = L_R[i] * R_L[i];
        }
        return res;
    }
}