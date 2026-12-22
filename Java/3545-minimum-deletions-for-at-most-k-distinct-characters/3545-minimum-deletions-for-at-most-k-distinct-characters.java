class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int ans = 0;
        int c = 0;
        for( char ch : s.toCharArray() ){
            freq[ch -'a']++;
        }
        Arrays.sort(freq);
        for( int i=25; i>=0 ; i-- ){
            if(freq[i] > 0 ) c++;
        }

        int del = c - k;
        if( del <= 0 ) return 0;
        int curr = 0;
        for( int i = 0; i < 26; i++ ){
            if(freq[i] > 0 &&  curr < del){
                ans += freq[i];
                curr++;
            } 
        }

        return ans;

        
    }
}