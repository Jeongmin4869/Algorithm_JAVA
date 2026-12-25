class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int min = arrays.get(0).get(0);
        int max = arrays.get(0).get(arrays.get(0).size()-1);
        int answer = Integer.MIN_VALUE;
        for(int i=1; i<arrays.size(); i++){
            List<Integer> list = arrays.get(i);
            int first = list.get(0);
            int last = list.get(list.size()-1);
            int dis1 = last-min;
            int dis2 = max-first;
            answer = Math.max(answer, Math.max(dis1, dis2));
            min = Math.min(min, first);
            max = Math.max(max, last);
        }

        return answer;
    }
}
