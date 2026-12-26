class Solution {
    public boolean isPossible(int[] nums) {
        Arrays.sort(nums);

        Map<Integer, Integer> count = new HashMap<>();
        Map<Integer, Integer> freq = new HashMap<>(); 
        // key : 부분 수열의 마지막 값
        // value : 해당 값으로 끝나는 부분 수열의 개수

        // 각 숫자의 전체 등장 횟수 저장
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        int N = nums.length;
        for (int i = 0; i < N; i++) {
            int s = nums[i];

            // 이미 다른 부분 수열을 만들 때 사용한 숫자라면 건너뜀
            if (count.get(s) == 0) continue;

            // 현재 숫자 s를 사용 처리
            count.put(s, count.get(s) - 1);

            // s-1로 끝나는 기존 부분 수열이 있다면
            // 해당 수열 뒤에 s를 추가
            if (freq.getOrDefault(s - 1, 0) > 0) {
                // 기존 수열은 이제 s-1로 끝나지 않으므로 감소
                freq.put(s - 1, freq.get(s - 1) - 1);

                // s로 끝나는 수열이 하나 증가
                freq.put(s, freq.getOrDefault(s, 0) + 1);
            }

            // 기존 수열에 추가할 수 없다면
            // s, s+1, s+2로 새로운 수열을 생성할 수 있는지 확인
            else if (count.getOrDefault(s + 1, 0) > 0 
                  && count.getOrDefault(s + 2, 0) > 0) {

                // 새로운 수열에 s+1, s+2를 사용 처리
                count.put(s + 1, count.get(s + 1) - 1);
                count.put(s + 2, count.get(s + 2) - 1);

                // 새로 만든 수열은 s+2로 끝남
                freq.put(s + 2, freq.getOrDefault(s + 2, 0) + 1);
            }

            // 기존 수열에 추가할 수도 없고
            // 새로운 길이 3의 수열을 만들 수도 없다면 실패
            else {
                return false;
            }
        }

        return true;
    }
}
