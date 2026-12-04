class Solution {
    public int mctFromLeafValues(int[] arr) {
        
        int pre = arr[0];
        int result = 0;
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<arr.length; i++){
            stack.push(arr[i]);
        }

        while(stack.size()>1){
            int right = stack.pop();
            int left = stack.pop();
            int parent = right*left;
            result += parent;
            stack.push(Math.max(right, left));
        }

        return result;
        
    }
}
