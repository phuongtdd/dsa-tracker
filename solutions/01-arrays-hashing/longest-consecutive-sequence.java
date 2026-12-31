import java.util.*;
class Solution {
    public int longestConsecutive(int[] nums) {
        //I will sort array as ascending before count the consecutive sequence number
        //This approach have O(nlogn), which fail O(n) restriction
        // int res = 1;
        // Arrays.sort(nums);
        // for(int i=1; i<nums.length; i++){
        //     if(nums[i]-1 == nums[i-1]){
        //         res += 1;
        //     }
        // }
        // return res;

        //So can I use contains() in HashSet to check the exist of x + 1 of x ?
        //HashSet also help me remove duplicate number
        if(nums.length == 0){
            return 0;
        }
        int max = 1;
        HashSet<Integer> hashSet = new HashSet<>();
        for(int i: nums){
            hashSet.add(i);
        }
        //I think I just counter pair of the i i+1 number instead of consecutive sequence
        //Maybe we need find the start of the sequence by using !contains(i-1)
        for(int i: hashSet){
            int j=i;
            int curr = 1;
            //Start of the sequence
            if(!hashSet.contains(j-1)){
                while(hashSet.contains(j+1)){
                    curr += 1;
                    j++;
                }
            }
            if(curr > max){
                max = curr;
            }
        }
        return max;
    }
}