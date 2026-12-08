class Solution {
    public String largestNumber(int[] nums) {
        int N = nums.length;
        String[] numStr = new String[N];
        for(int i=0; i<N; i++){
            numStr[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(numStr, (o1, o2) -> {
            String str1 = o1+o2;
            String str2 = o2+o1;
            if(str1.compareTo(str2) <= 0) return 1;
            else return -1;
        });

        StringBuilder sb = new StringBuilder();
        for(String str : numStr){
            sb.append(str);
        }

        String result = sb.toString();
        if(sb.charAt(0) == '0') return "0";
        return result;
    }
}
