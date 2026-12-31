import java.util.*;

class Solution {
    public int solution(int N, int[][] road, int K) {
        int answer = 0;
        int[] dist = new int[N+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        List<int[]>[] list = new ArrayList[N+1];
        for(int i=1; i<=N; i++) {
            list[i] = new ArrayList<int[]>();
        }
        for(int[] r : road) {
            int a = r[0];
            int b = r[1];
            int c = r[2];   //시간
            list[a].add(new int[]{b, c});
            list[b].add(new int[]{a, c});
        }
        pq.offer(new int[]{1, 0});
        dist[1] = 0;
        
        while(!pq.isEmpty()) {
            int[] now = pq.poll();
            int town = now[0];  // 지금 방문한 노드
            int time = now[1];  // 여기까지 거쳐온 시간
            
            if(dist[town] < time) {
                continue;
            }
            
            for(int[] next : list[town]) {
                if(dist[next[0]] > dist[town] + next[1]) {
                    dist[next[0]] = dist[town] + next[1];
                    pq.offer(new int[] {next[0], dist[next[0]]});
                }
            }
            
        }
        for(int i=1; i<=N; i++) {
            if(dist[i] <= K) {
                answer++;
            }
        }
        return answer;
    }
}