class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        int n = nums.length;
        for( int i = 0; i < n ; i++ ){
            long minm = nums[i];
            long maxm = nums[i];
            for( int j = i+1 ; j < n ; j++ ){
                minm = Math.min(nums[j],minm);
                maxm = Math.max(nums[j] , maxm);
                ans += (maxm - minm);
            }
        }

        return ans;
    }
}