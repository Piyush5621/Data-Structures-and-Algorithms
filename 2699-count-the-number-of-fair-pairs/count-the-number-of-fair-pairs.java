class Solution {
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        return countGe(nums, lower) - countGe(nums, upper+1);
    }

    public long countGe(int nums[], long num ){
        int i = 0;
        int j = nums.length-1;
        long count = 0;

        while( i < j ){
            if(nums[i] +  nums[j] >= num ){
                count += j - i;
                j--;
            }
            else i++;
        }

        return count;
    }

}