class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();

        for( int i =0; i< s.length(); i++ ){
            char ch = s.charAt(i);
            if( ans.length() > 0 && checkAdj(ch ,ans.charAt(ans.length()-1))){
                ans.setLength(ans.length()-1);
            }
            else ans.append(ch);
        }

        return ans.toString();
    }

    private boolean checkAdj(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}