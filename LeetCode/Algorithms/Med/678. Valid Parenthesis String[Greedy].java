class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> left = new Stack<>();
        Deque<Integer> star = new ArrayDeque<>();

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c == '('){
                left.add(i);
            }
            else if (c == '*'){
                star.offer(i);
            }
            else {
                if(left.isEmpty()){
                    if(star.isEmpty()) return false;
                    else star.pollFirst(); // 중요
                }
                else {
                    left.pop();
                }
            }
        }
        
        if(left.size() > star.size()) return false;
        while(!left.isEmpty()){
            if(left.peek() > star.peekLast()) return false;
            left.pop();
            star.pollLast(); // 중요
        }
        return true;
    }
}

/*
class Solution {
    public boolean checkValidString(String s) {
        int count = 0;
        int left = 0;
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c == '('){
                left += 1;
            }
            else if (c == '*' && left > 0){
                count += 1;
            }
            else {
                if(left == 0 && count > 0) count -= 1;
                else if (left == 0) return false;                
                else left -= 1;                
            }
        }
        return left <= count? true:false;
    }
}
*/
