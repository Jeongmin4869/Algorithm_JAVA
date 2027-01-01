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
