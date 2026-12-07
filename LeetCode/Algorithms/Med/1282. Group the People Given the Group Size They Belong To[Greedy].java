class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        Map<Integer, List<Integer>> m = new HashMap<>();
        for(int i=0; i<groupSizes.length; i++){
            List<Integer> list = m.getOrDefault(groupSizes[i], new ArrayList<>());
            list.add(i);
            m.put(groupSizes[i],list);
        }

        List<List<Integer>> result = new ArrayList<>();
        for(int key : m.keySet()){
            int size = key;
            List<Integer> grouplist = m.get(key);            
            for(int i=0; i<grouplist.size()/key; i++){
                List<Integer> list = new ArrayList<>();
                for(int j=0; j<size; j++){
                    int idx = grouplist.get(i*key+j);
                    list.add(idx);
                }
                result.add(list);
            }
        }
        return result ; 
    }
}
