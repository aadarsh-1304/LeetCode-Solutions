class Solution {
    public int secondHighest(String s) {
        boolean[] seen=new boolean[10];
        for (int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if (Character.isDigit(ch)){
                seen[ch-'0']=true;
            }
        }
        int count=0;
        for (int i=9; i>=0; i--){
            if (seen[i]){
                count++;
                if (count==2){
                    return i;
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna