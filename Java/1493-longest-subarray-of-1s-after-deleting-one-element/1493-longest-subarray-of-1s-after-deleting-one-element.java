class Solution {
    public int longestSubarray(int[] nums) {
        int count  = 0;
        int left = 0;
        int n = nums.length;
        int ans = 0;
        for( int i = 0; i < n; i++ ){
            if( nums[i] == 0){
                count++;
            }
            while( count > 1 ){
                if( nums[left] == 0){
                    count--;
                }
                left++;
            }
            ans = Math.max(i - left , ans);
        }
        return ans;
    }
}