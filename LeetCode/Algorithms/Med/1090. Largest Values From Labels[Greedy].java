class Solution {

    public static class Node implements Comparable<Node>{
        int value;
        int idx;
        Node(int value, int idx){
            this.value = value;
            this.idx = idx;
        }
        
        public int compareTo(Node o){
            return o.value - this.value;
        }
    }

    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int N = values.length;        
        Map<Integer, Integer> m = new HashMap<>();
        List<Node> list = new ArrayList<>();

        for(int i=0; i<N; i++){
            int value = values[i];
            int idx = labels[i];
            list.add(new Node(value, idx));
        }
        Collections.sort(list);
        int sum = 0;
        int useCount = 0;
        for(Node node : list){
            int value = node.value;
            int idx = node.idx;

            if(m.getOrDefault(idx, 0) >= useLimit) 
                continue;
                
            sum += value;
            m.put(idx, m.getOrDefault(idx, 0)+1);
            useCount += 1;

            if(useCount == numWanted) break;
        }

        return sum;
    }
}
