class Solution {
    public long maxProduct(int[] nums) {
        long a = 0;
        long b = 0;
        for( int x : nums ){
            long absV = Math.abs(x);
            if( absV > a ){
                b = a;
                a = absV;
            }
            else if( absV > b ){
                b = absV;
            }
        } 
        return (long) a * b *100000 ;
    }
}