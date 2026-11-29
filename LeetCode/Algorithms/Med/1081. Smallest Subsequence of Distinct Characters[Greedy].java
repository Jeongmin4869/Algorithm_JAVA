class Solution {
// int[] lastIndex: 각 문자가 마지막으로 등장하는 위치
// boolean[] visited: 이미 결과에 포함된 문자인지 확인
// Stack<Character>: 현재까지 선택한 문자 관리
    public String smallestSubsequence(String s) {
        Stack<Character> stack = new Stack<>();
        int[] lastIndex = new int[26];
        boolean[] visited = new boolean[26];
        Arrays.fill(lastIndex, -1);

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            int idx = c-'a';
            lastIndex[idx] = i;
        }

        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            int idx = c-'a';

            if(visited[idx]) continue;

            while(!stack.isEmpty() && stack.peek()>c && lastIndex[stack.peek()-'a'] > i){
                char last = stack.pop();
                visited[last-'a'] = false;
            }

            stack.add(c);
            visited[idx] = true;
        }

        String answer = "";
        while(!stack.isEmpty()){
            answer = stack.pop() + answer ;
        }

        return answer;
    }
}
