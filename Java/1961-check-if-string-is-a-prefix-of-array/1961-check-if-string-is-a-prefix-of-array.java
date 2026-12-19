class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int k = 0;
        int prevIdx = -1;
        for( String st :  words ){
            if( s.indexOf(st) !=  -1 ){
                if( prevIdx == -1 ){
                    prevIdx = s.indexOf(st);
                }
                else{
                    if( s.indexOf(s) < prevIdx ){
                        return false;
                    }
                }
                k += st.length();
                if( k == n  ) return true;
            } 
            else{
                return false;
            }
        }

        return k == n;
    }

}