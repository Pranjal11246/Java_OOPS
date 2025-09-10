import java.util.*;
class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i++){
            for(int j=nums.length-1;j>i;j--){
                int left=i+1;
                int right=j-1;

                while(left<right){
                    int sum=nums[i]+nums[left]+nums[right] + nums[j];
                    if(sum==target){
                        res.add(Arrays.asList(nums[i],nums[left],nums[right],nums[j]));
                        left++;
                        right--;
                    }else if(sum>target){
                        right--;
                    }else{
                        left++;
                    }
                }
            }
        }
        List<List<Integer>> finalres= res.stream().distinct().toList();
        return finalres;
    }
}