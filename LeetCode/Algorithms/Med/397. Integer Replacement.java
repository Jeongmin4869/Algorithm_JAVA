class Solution {
    public int integerReplacement(int n) {
        int[] count = new int[n+2];
        Arrays.fill(count,n);
        count[n] = 0;
        for(int i=n; i>0; i--){
            if(i%2==0){
                count[i/2] = Math.min(count[i/2], count[i]+1);
            }
            else if(i%2==1){
                count[i+1] = Math.min(count[i+1], count[i]+1);
                count[i-1] = Math.min(count[i-1], count[i]+1);
            }
        }
        return count[1];
    }
}397. Integer Replacement
