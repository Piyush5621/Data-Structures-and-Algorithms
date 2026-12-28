class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean bulb[] = new boolean[n];
        int diff[] = new int[n+1];
        for(int i=0; i<n; i++){
            if(lights[i]>0){
                int l = Math.max(0,i-lights[i]);
                int r = Math.min(n-1,i+lights[i]);

                diff[l]++;
                if(r+1<n){
                    diff[r+1]--;
                }
            }
        }
        int active =0;
        for(int i=0;i<n;i++){
            active+=diff[i];
            bulb[i] = active>0;
        }

        
        int c = 0;
        int ans =0;
        for(int i=0;i<n;i++){
            if(!bulb[i]){
                c++;

            }
            else{
                if(c>0){
                    ans +=(c+2)/3;
                }
                c=0;
            }
        }
        if(c>0){
            ans+=(c+2)/3;
        }
        return ans;
    }
}