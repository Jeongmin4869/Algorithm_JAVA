// O(N)
class Solution {
    public int maximumSwap(int num) {
        String numstr = String.valueOf(num);        
        int N = numstr.length();
        int[] maxIndex = new int[N];

        maxIndex[N-1] = N-1;
        for(int i=N-2; i>=0; i--){            
            if(numstr.charAt(i) > numstr.charAt(maxIndex[i+1])){                                
                maxIndex[i] = i;
            }
            else {
                maxIndex[i] = maxIndex[i+1];
            }
        }

        StringBuilder now = new StringBuilder(numstr);
        for(int i=0; i<N-1; i++){
            if(numstr.charAt(maxIndex[i]) == numstr.charAt(i)) continue;
            now.setCharAt(i,  numstr.charAt(maxIndex[i]));
            now.setCharAt(maxIndex[i],  numstr.charAt(i));
            break;
        }

        return Integer.valueOf(now.toString());
    }
}

/*

// O(N^2)
class Solution {
    public int maximumSwap(int num) {
        int max = num;
        String numstr = String.valueOf(num);
        int N = numstr.length();
        for(int i=0; i<N-1; i++){
            for(int j=i+1; j<N; j++){
                StringBuilder now = new StringBuilder(numstr);
                now.setCharAt(i,  numstr.charAt(j));
                now.setCharAt(j,  numstr.charAt(i));
                max = Math.max(max, Integer.valueOf(now.toString()));
            }
        }

        return max;
    }
}

*/
