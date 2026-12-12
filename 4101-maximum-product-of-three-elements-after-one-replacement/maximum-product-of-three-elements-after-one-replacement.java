class Solution {
    public long maxProduct(int[] nums) {
    if (nums.length == 3) {
        long a = nums[0];
        long b = nums[1];
        long c = nums[2];
        long ans = a * b * c;
        ans = Math.max(ans, 100000L * b * c);
        ans = Math.max(ans, -100000L * b * c);
        ans = Math.max(ans, 100000L * a * c);
        ans = Math.max(ans, -100000L * a * c);
        ans = Math.max(ans, 100000L * a * b);
        ans = Math.max(ans, -100000L * a * b);

        return ans;
    }
    int min1 = Integer.MAX_VALUE;
    int min2 = Integer.MAX_VALUE;
    int max1 = Integer.MIN_VALUE;
    int max2 = Integer.MIN_VALUE;
    int max3 = Integer.MIN_VALUE;
    for(int i = 0;i<nums.length;i++){
        if(nums[i] >= max1){
            max3 = max2;
            // max3i = max2i;
            max2 = max1;
            // max2i = max1i;
            max1 = nums[i];

        }
        else if(nums[i] >= max2 && nums[i] < max1){
            max3 = max2;
            max2 = nums[i];
            // max2i = i;
        }
        else if( nums[i] >= max3 && nums[i] < max2){
            max3 = nums[i];
            // max3i = i;
        }

        if(nums[i] <= min1){
            min2 = min1;
            min1 = nums[i];
            // min1i = i;
        }
        else if(nums[i] <= min2 && nums[i] > min1){
            min2 = nums[i];
            // min2i = i;
        }
    }
    long ans = Long.MIN_VALUE;
    ans = Math.max(ans,100000L*max1*max2);
    ans = Math.max(ans,100000L*min1*min2);
    ans = Math.max(ans,-100000L*min1*max1);
    // ans = Math.max(ans,-100000L*max1*max2);
    ans = Math.max(ans,1L*max1*max2*max3);
    ans = Math.max(ans,1L*max1*min2*min1);
    return ans;
    }
}