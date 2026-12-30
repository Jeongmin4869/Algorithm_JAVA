class Solution {
    public int smallestRangeII(int[] nums, int k) {
        Arrays.sort(nums);
        int N = nums.length;
        int min = nums[N-1];

        for(int i=0; i<N; i++){
            int[] arr = nums.clone();
            for(int j=0; j<N; j++){
                int now = arr[j];
                if(j<i) arr[j] = now+k;
                else arr[j] = now-k;
            }
            Arrays.sort(arr);
            min = Math.min(min, arr[N-1] - arr[0]);
        }
        return min;
    }
}
