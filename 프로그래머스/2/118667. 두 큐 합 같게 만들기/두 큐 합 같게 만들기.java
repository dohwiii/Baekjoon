import java.util.*;

class Solution {
    public int solution(int[] queue1, int[] queue2) {
        int answer = -1;
        int q1Size = queue1.length;
        int q2Size = queue2.length;
        long q1Sum = 0, q2Sum = 0;
        long targetSum = 0;
        Queue<Integer> q1 = new ArrayDeque<>();
        Queue<Integer> q2 = new ArrayDeque<>();
        
        for(int i=0; i<queue1.length; i++) {
            int a = queue1[i];
            targetSum += a;
            q1Sum += a;
            q1.offer(a);
        }
        for(int i=0; i<queue2.length; i++) {
            int a = queue2[i];
            targetSum += a;
            q2Sum += a;
            q2.offer(a);
        }
        if(targetSum % 2 != 0) {    // 전체합이 홀수라면
            return -1;
        }
        targetSum = targetSum / 2;  // 목표합
        if(q1Sum == targetSum && q2Sum == targetSum) {  // 처음부터 똑같음
            return 0;
        }
        int cnt = 0;
        while(cnt < (q1Size + q2Size) * 2) {
            if(q1Sum > q2Sum) {
                // q1에서 빼서 q2 주기
                int num = q1.poll();
                q2.offer(num);
                q1Sum -= num;
                q2Sum += num;
                cnt++;  // 횟수 증가
            }
            else if(q1Sum < q2Sum) {
                // q2에서 빼서 q1주기
                int num = q2.poll();
                q1.offer(num);
                q1Sum += num;
                q2Sum -= num;
                cnt++;
            }
            else {  // 합이 같을 때!
                answer = cnt;
                break;
            }
        }
        
        // 방법 없다면 -1
        return answer;
    }
}