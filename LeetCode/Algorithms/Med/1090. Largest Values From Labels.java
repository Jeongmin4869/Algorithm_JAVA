class Solution {

    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int N = values.length;        
        Map<Integer, List<Integer>> m = new HashMap<>();
        int[] usecount = new int[N];
        for(int i=0; i<N; i++){
            int label = labels[i];
            int value = values[i];
            if(m.containsKey(label)){
                List<Integer> list = m.get(label);
                list.add(value);
                m.put(label, list);
            }
            else {
                List<Integer> list = new ArrayList<>();
                list.add(value);
                m.put(label, list);
            }
        }

        int sum = 0;
        for(int key : m.keySet()){
            if(usecount[key] == useLimit) continue;

            List<Integer> list = m.get(key);
            if(list.size() > 0) {
                usecount[key] += 1;
                list.sort(Collections.reverseOrder());
                sum += list.get(0);
                list.remove(0);
                numWanted -= 1;
            }

            if(numWanted == 0) break;

        }
        return sum ;
    }
}
