class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long ans=0;
        for (int i=0; i<n; i++){
            int min=nums[i];
            int max=nums[i];
            for (int j=i; j<n; j++){
                min=Math.min(min, nums[j]);
                max=Math.max(max, nums[j]);
                ans+=(long) max-min;
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna