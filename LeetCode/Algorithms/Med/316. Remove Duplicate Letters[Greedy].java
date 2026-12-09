class Solution {
    public String removeDuplicateLetters(String s) {
        int N = s.length();
        int[] lastidx = new int[27];
        boolean[] used = new boolean[27];
        for(int i=0; i<N; i++){
            char c = s.charAt(i);
            lastidx[c-'a'] = i;
        }

        Stack<Character> stack = new Stack<>();
        for(int i=0; i<N; i++){
            char c = s.charAt(i);

            if(used[c -'a']) continue ;
            
            while(!stack.isEmpty()){
                char top = stack.peek();
                if(top > c && lastidx[top-'a'] > i){
                    stack.pop();
                    used[top -'a'] = false;
                }
                else break;
            }

            if(!used[c-'a']) {
                stack.push(c);
                used[c-'a'] = true;
            }
        }

        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.insert(0, stack.pop());
        }

        return sb.toString();
    }
}
