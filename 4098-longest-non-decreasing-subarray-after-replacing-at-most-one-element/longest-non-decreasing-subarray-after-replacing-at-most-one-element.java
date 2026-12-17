class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if( n == 1) return 1;
        int L[] = new int[n];
        int R[] = new int[n];
        Arrays.fill(L,1);
        Arrays.fill(R,1);
        L[0] = 1;
        R[n-1] = 1;
        for( int i = 1; i < n; i++ ){
            if( nums[i] >= nums[i-1] ){
                L[i] = L[i-1] + 1;
            }
        }

        for( int i = n-2; i >=0 ; i-- ){
            if( nums[i+1] >= nums[i]){
                R[i] = R[i+1] + 1;
            }
        }  

        int ans = 0;
        for( int i = 0; i < n ; i++ ){
            if( i == 0) {
                ans = Math.max( ans, R[i+1] + 1);
            }
            else if( i == n - 1){
                ans = Math.max( ans, L[i-1] + 1);
            }
            else{
                ans = Math.max(ans, L[i-1] + 1);
                ans = Math.max(ans , R[i+1]+1);


                if( nums[i-1] <= nums[i+1]){
                    ans = Math.max( ans, L[i-1] + 1 + R[i+1]);
                }
            }
        }

        return ans;

    }
}