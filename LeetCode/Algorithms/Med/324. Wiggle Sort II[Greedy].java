class Solution {
    public void wiggleSort(int[] nums) {
        int N = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int left = (N-1)/2;
        int right = N-1;
        for(int i=0; i<N; i+=2 ){
            nums[i] = sorted[left--];
            if(i+1<N) nums[i+1] = sorted[right--];
        }
        return ;
    }
}
