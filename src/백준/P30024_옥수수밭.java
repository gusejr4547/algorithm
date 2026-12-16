package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

public class P30024_옥수수밭 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int[][] grid = new int[N][M];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        int K = Integer.parseInt(br.readLine());

        // 처음 시작은 옥수수밭 바깥을 돌아다니면서 옥수수밭 바깥과 인접한 칸의 옥수수를 수확
        // 옥수수밭 안에서 옥수수를 수확한 칸으로만 돌아다니면서 상하좌우로 인접한 칸의 옥수수를 수확

        // K 그루의 옥수수만 수확
        // 수확할수있는 가장 가치가 높은 옥수수를 수확하는과정을 K번 반복

        boolean[][] visit = new boolean[N][M];
        PriorityQueue<Corn> pq = new PriorityQueue<>((a, b) -> Integer.compare(b.value, a.value));

        // 가장자리
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (i == 0 || j == 0 || i == N - 1 || j == M - 1) {
                    visit[i][j] = true;
                    pq.offer(new Corn(grid[i][j], i, j));
                }
            }
        }

        int[] dy = {0, 0, 1, -1};
        int[] dx = {1, -1, 0, 0};

        StringBuilder sb = new StringBuilder();
        while (K-- > 0 && !pq.isEmpty()) {
            Corn corn = pq.poll();
            sb.append(corn.y + 1).append(" ").append(corn.x + 1).append('\n');

            // 다음 수확가능 장소 갱신
            for (int d = 0; d < 4; d++) {
                int ny = corn.y + dy[d];
                int nx = corn.x + dx[d];

                if (ny < 0 || nx < 0 || ny >= N || nx >= M || visit[ny][nx]) {
                    continue;
                }

                visit[ny][nx] = true;
                pq.offer(new Corn(grid[ny][nx], ny, nx));
            }
        }

        System.out.println(sb);
    }

    private static class Corn {
        int value, y, x;

        public Corn(int value, int y, int x) {
            this.value = value;
            this.y = y;
            this.x = x;
        }
    }
}
