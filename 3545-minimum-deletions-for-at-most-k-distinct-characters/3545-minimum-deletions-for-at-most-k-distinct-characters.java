class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for (char ch: s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int distinct=0;
        for (int i=0; i<26; i++){
            if (freq[i]>0){
                distinct++;
            }
        }
        int ans=0;
        int remove=distinct-k;
        for (int i=0; i<26 && remove>0; i++){
            if (freq[i]>0){
                ans+=freq[i];
                remove--;
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna