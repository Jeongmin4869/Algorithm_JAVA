class Solution {
    public String removeKdigits(String num, int k) {        
        Stack<Integer> stack = new Stack<>();

        for(int i=0; i<num.length(); i++){
            int n = num.charAt(i) - '0';
            while(k>0 && !stack.isEmpty() && stack.peek()>n){
                stack.pop();    
                k -- ;            
            }
            stack.push(n);
        }

        while(k>0){
            stack.pop();   
            k--;
        }

        if(stack.size() == 0) return "0";

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.insert(0, String.valueOf(stack.pop()));
        }
        
        while(sb.length() > 1 && sb.charAt(0) == '0'){
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }
}
