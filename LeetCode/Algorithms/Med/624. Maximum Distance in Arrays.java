class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int min = Integer.MAX_VALUE;
        int max = 0;
        for(List<Integer> list : arrays){
            int first = list.get(0);
            int last = list.get(list.size()-1);
            if(last-min >= max-first){
                max = last;
            }
            else {
                min = first;
            }
        }

        return max-min;
    }
}
