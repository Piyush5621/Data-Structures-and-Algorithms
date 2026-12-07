class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        StringBuilder str = new StringBuilder(hamsters);
        int ans = 0;
        for( int i = 0; i < n ; i++ ){
            char ch = str.charAt(i);

            if( ch == '.' || ch =='B') continue;

            if( i > 0 && str.charAt(i-1) == 'B') continue;

            if( i < n-1 && str.charAt(i+1) == '.'){
                ans++;
                str.setCharAt(i+1,'B');
            }
            else if( i > 0 && str.charAt(i-1) == '.'){
                ans++;
                str.setCharAt(i-1, 'B');
            }
            else return -1;
        }
        System.out.println(str.toString());
        return ans;

    }
}