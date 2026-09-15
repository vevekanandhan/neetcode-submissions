class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l = 0;
        int res = Integer.MAX_VALUE;
        int prefixSum = 0;

        for(int r = 0; r < nums.length; r++)
        {
            prefixSum += nums[r];

            while(prefixSum >= target)
            {
                res = Math.min(res, (r - l) + 1);
                prefixSum -= nums[l];
                l++;
            } 
        }

        return res == Integer.MAX_VALUE ? 0 : res;
    }
}