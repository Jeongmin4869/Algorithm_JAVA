class Solution {
    public int mctFromLeafValues(int[] arr) {
        
        int pre = arr[0];
        int result = 0;
        Stack<Integer> stack = new Stack<>();        
        for(int i=0; i<arr.length; i++){
            int num = arr[i];
            while(!stack.isEmpty()){                
                
                if(stack.peek() >= arr[i]) break;

                int mid = stack.pop();
                
                if(!stack.isEmpty()){
                    int left = stack.peek();
                    if(left>=num) result += mid*num;
                    else result += mid * left;
                }
                else {
                    result += mid*num;
                }
                
            }
            stack.push(num);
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
