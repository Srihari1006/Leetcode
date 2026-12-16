class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if(k<=1) return 0;
        int l = 0;
        int p = 1;
        int ans = 0;
        for(int e = 0;e<nums.length;e++){
            p *= nums[e];
            while(p >= k && l <=e){
                p /= nums[l];
                l++;
            }
            ans += e-l+1;
        }
        return ans;
    }
}