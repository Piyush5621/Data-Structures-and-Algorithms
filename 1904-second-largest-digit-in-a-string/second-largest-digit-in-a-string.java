class Solution {
    public int secondHighest(String s) {
        int scndLar = -1;
        int larg = -1;

        for( char c : s.toCharArray() ){
            if( c >='0' && c <= '9' ){
                int num =(int) (c -'0');
                if(num > larg ){
                    scndLar = larg;
                    larg = num;
                }
                else if( num > scndLar && num < larg ){
                    scndLar = num;
                }
            }
            
        }

        return scndLar;
    }
}