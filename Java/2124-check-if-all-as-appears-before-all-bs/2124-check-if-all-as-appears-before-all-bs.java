class Solution {
    public boolean checkString(String s) {
        int b = 0;
        int a = 0;

        for( int i = 0; i < s.length(); i++ ){
            char c = s.charAt(i);

            if(c == 'a'){
                if(b > 0 ) return false;
                a++;
            }
            else{
                b++;
            }
        }
        return true;
    }
}