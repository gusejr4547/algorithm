package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

public class P30206_차량_배치 {
    static int MOD = 1_000_000_007;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        List<Integer>[] adj = new List[N + 1];
        for (int i = 0; i <= N; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            adj[a].add(b);
            adj[b].add(a);
        }

        // 여러지점에 배치. 지점은 총 N개. 각 장소에 1개만 배치가능
        // M개 도로가 있는데 도로가 있으면 차량 이동 가능. 도로 당 1분 걸림.
        // 차량은 1번으로 동시에 이동함. 여러 차가 동시에 특정 지점에 도달하면 충돌 사고.
        // 충돌 사고 안나게 배치하는 방법 개수 구하기

        // 1번에서 출발 다른 곳 최단 거리
        int[] dist = new int[N + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(1);
        dist[1] = 0;
        int[] count = new int[N];
        count[0] = 1;

        while (!queue.isEmpty()) {
            int cur = queue.poll();

            for (int next : adj[cur]) {
                if (dist[next] > dist[cur] + 1) {
                    dist[next] = dist[cur] + 1;
                    queue.offer(next);
                    count[dist[next]]++;
                }
            }
        }

//        System.out.println(Arrays.toString(dist));
//        System.out.println(Arrays.toString(count));

        long answer = 1;
        for (int i = 0; i < N; i++) {
            answer = (answer * (count[i] + 1)) % MOD;
        }
        answer -= 1;

        System.out.println(answer);
    }
}
