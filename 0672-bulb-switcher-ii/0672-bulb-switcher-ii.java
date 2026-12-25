class Solution {
    public int flipLights(int n, int presses) {
        Set<Integer> set=new HashSet<>();
        set.add(0);
        int[] buttons= new int[4];
        for (int i=0; i<Math.min(n, 6); i++){
            buttons[0]|=(1<<i);
            if ((i+1)%2==0){
                buttons[1]|=(1<<i);
            }
            if ((i+1)%2==1){
                buttons[2]|=(1<<i);
            }
            if (i%3==0){
                buttons[3]|=(1<<i);
            }
        }
        for (int p=0; p<presses; p++){
            Set<Integer> next=new HashSet<>();
            for (int state: set){
                for (int button: buttons){
                    next.add(state^button);
                }
            }
            set=next;
        }
        return set.size();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna