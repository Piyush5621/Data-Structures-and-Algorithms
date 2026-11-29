class Solution {
    public boolean canAliceWin(int n) {
        int start = 10;
        boolean alice = true;
        while( n >= start ){
            n = n - start;
            start--;
            alice = !alice;
        }
        return !alice;
    }
}