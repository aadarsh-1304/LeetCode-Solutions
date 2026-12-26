class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr=new boolean[101];
        for (int bulb: bulbs){
            arr[bulb]=!arr[bulb];
        }
        List<Integer> ans=new ArrayList<>();
        for (int i=1; i<=100; i++){
            if (arr[i]){
                ans.add(i);
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna