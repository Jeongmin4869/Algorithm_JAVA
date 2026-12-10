class Solution {
    public int wiggleMaxLength(int[] nums) {
        int N = nums.length;
        int[] dis = new int[N+1];

        int len = 0;        
        int pre = 0;
        for(int i=1; i<N; i++){
            dis[i] = nums[i-1] - nums[i];
            if(dis[i] != 0 && dis[i]*dis[pre]<=0){                
                len += 1;
                pre = i;
            }
            
        }
        return len+1;
    }
}
