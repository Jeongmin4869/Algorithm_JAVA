class Solution {
    public void wiggleSort(int[] nums) {
        int N = nums.length;
        int[] arr = new int[N];
        Arrays.sort(nums);
        for(int i=0; i<N/2; i++){
            arr[i] = nums[i];
            arr[N-1-i] = nums[N-1-i];
            
        }
        arr[N/2] = nums[N/2];

        System.out.print(arr);

        return ;
    }
}
