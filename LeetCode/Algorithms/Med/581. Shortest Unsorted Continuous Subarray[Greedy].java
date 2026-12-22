class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int[] arr = nums.clone();
        Arrays.sort(arr);        
        int N = nums.length;
        int s = N, e = 0;
        
        for(int i=0; i<N; i++){
            if(arr[i] != nums[i]){
                s = Math.min(s, i);
                e = Math.max(e, i);
            }
        }
        return s==N?0:e-s+1;
    }
}
