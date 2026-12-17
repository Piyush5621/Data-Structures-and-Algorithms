class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int L[] = new int[n];
        int R[] = new int[n];
        Arrays.fill(L,2);
        Arrays.fill(R,2);
        L[0] = 1;
        R[n-1] = 1;
        int dp = nums[1] - nums[0];
        for( int i = 1; i < n; i++ ){
            if( nums[i] - nums[i-1] == dp ){
                L[i] = L[i-1] + 1;
            }
            else{
                dp = nums[i] - nums[i-1];
            }
        }

        int ds = nums[n-1] - nums[n-2];

        for( int i = n-2; i >=0 ; i-- ){
            if( ds == nums[i+1] - nums[i]){
                R[i] = R[i+1] + 1;
            }
            else{
                ds =  nums[i+1] - nums[i];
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
                int diff = nums[i+1] - nums[i-1];
                ans = Math.max(ans, L[i-1]+1);
                ans = Math.max( ans, R[i+1]+1);
                if (diff % 2 != 0) continue;
                int d = diff/2; 
                int tempL = 1;
                int tempR = 1;
                if( i >=2 && nums[i-1] - nums[i-2] == d){
                    tempL = L[i-1];
                }
                if( i <= n-3 && nums[i+2] - nums[i+1] == d){
                    tempR = R[i+1] ;
                }
                ans = Math.max( ans, tempL + 1 + tempR);
            }
        }

        return ans;


    }
}