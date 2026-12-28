class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];
        for (int i=0; i<n; i++){
            if (lights[i]>0){
                int left=(int) Math.max(0L, (long) i-lights[i]);
                int right=(int) Math.min(n-1L, (long) i+lights[i]);
                diff[left]++;
                diff[right+1]--;
            }
        }
        boolean[] visible=new boolean[n];
        int count=0;
        for (int i=0; i<n; i++){
            count+=diff[i];
            visible[i]=count>0;
        }
        int ans=0;
        for (int i=0; i<n; i++){
            if (!visible[i]){
                ans++;
                int pos=Math.min(i+1, n-1);
                for (int j=Math.max(0, pos-1); j<=Math.min(n-1, pos+1); j++){
                    visible[j]=true;
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna