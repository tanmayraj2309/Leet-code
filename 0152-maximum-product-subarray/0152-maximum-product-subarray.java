class Solution {
    public int maxProduct(int[] nums) {
        
        int maxi=nums[0];
        int maxproduct= nums[0];
        int minproduct= nums[0];
        for(int i=1;i<nums.length;i++){
            int tempmax=Math.max(nums[i],Math.max(nums[i]*maxproduct,nums[i]*minproduct));
            int tempmin=Math.min(nums[i],Math.min(nums[i]*maxproduct,nums[i]*minproduct));
             maxproduct = tempmax;
            minproduct = tempmin;

            maxi = Math.max(maxi, maxproduct);
        }
        return maxi;
    }
}