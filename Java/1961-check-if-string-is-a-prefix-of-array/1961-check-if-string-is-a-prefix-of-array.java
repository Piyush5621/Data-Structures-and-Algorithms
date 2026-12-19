class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int count = 0;
        for( String word : words ){
            if(!s.startsWith(word, count)){
                return false;
            }
            count += word.length();
            if( count == s.length()) return true;
        }
        return false;

    }

}