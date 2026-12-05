class Solution {
    public String resultingString(String s) {
        Stack<Character>  st = new Stack<>();

        for( int i =0; i< s.length(); i++ ){
            char ch = s.charAt(i);
            if( !st.isEmpty() && checkAdj(ch ,st.peek())){
                st.pop();
            }
            else st.push(ch);
        }
        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        ans.reverse();
        return ans.toString();
    }

    private boolean checkAdj(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}