class Solution {
    public boolean canConstruct(String s, int k) {

        if(k>s.length()) return false;

        Map<Character, Integer> m = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            m.put(c, m.getOrDefault(c, 0)+1);
        }

        //홀수가 K개 이하라면 가능
        int odd = 0;        
        for(char key : m.keySet()){
            if(m.get(key)%2!=0) odd+=1;
        }

        return odd<=k?true:false;
    }
}
