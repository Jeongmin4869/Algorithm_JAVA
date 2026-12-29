class Solution {

    public static class Node implements Comparable<Node>{
        int num=0;
        int idx=0;
        Node(int num, int idx){
            this.num = num;
            this.idx = idx;
        }

        public int compareTo(Node o){
            return this.num - o.num;
        }
    }

    public int[] advantageCount(int[] nums1, int[] nums2) {
        int N = nums1.length;
        List<Node> list = new ArrayList<>();
        int[] result = new int[N];
        for(int i=0; i<N; i++){
            list.add(new Node(nums2[i], i));
        }

        Collections.sort(list);
        Arrays.sort(nums1);
        int left = 0, right = N-1;
        for(int nums : nums1){
            if(nums > list.get(left).num){
                result[list.get(left++).idx] = nums;
            }else {
                result[list.get(right--).idx] = nums;
            }
        }

        return result;
    }
}
