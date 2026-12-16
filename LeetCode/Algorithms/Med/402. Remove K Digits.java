class Solution {
    public String removeKdigits(String num, int k) {        
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<num.length(); i++){
            int n = num.charAt(i) - '0';
            if(!stack.isEmpty() && stack.peek()>n){
                stack.pop();
                stack.push(n);
            }
        }

        if(stack.size() == 0) return "0";

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(String.valueOf(stack.pop()));
        }
        
        return sb.toString();
    }
}
