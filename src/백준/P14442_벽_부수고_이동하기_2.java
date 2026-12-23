package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class P14442_벽_부수고_이동하기_2 {
    // 1은 벽
    // 벽을 K개까지 부수고 이동할 수 있다.
    // (0,0) (N-1,M-1) 최단 경로 구하기

    static int[] dy = {0, 0, 1, -1};
    static int[] dx = {1, -1, 0, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int[][] map = new int[N][M];
        for (int i = 0; i < N; i++) {
            String s = br.readLine();
            for (int j = 0; j < M; j++) {
                map[i][j] = s.charAt(j) - '0';
            }
        }

        int answer = -1;

        boolean[][][] visit = new boolean[N][M][K + 1];
        ArrayDeque<State> queue = new ArrayDeque<>();
        queue.offerFirst(new State(0, 0, 1, 0));
        visit[0][0][0] = true;

        while (!queue.isEmpty()) {
            State cur = queue.poll();

            if (cur.y == N - 1 && cur.x == M - 1) {
                answer = cur.dist;
                break;
            }

            for (int d = 0; d < 4; d++) {
                int ny = cur.y + dy[d];
                int nx = cur.x + dx[d];

                if (ny < 0 || nx < 0 || ny >= N || nx >= M) {
                    continue;
                }

                if (map[ny][nx] == 0 && !visit[ny][nx][cur.block]) {
                    queue.offer(new State(ny, nx, cur.dist + 1, cur.block));
                    visit[ny][nx][cur.block] = true;
                }

                // 벽 부수기
                if (map[ny][nx] == 1 && cur.block < K && !visit[ny][nx][cur.block + 1]) {
                    queue.offer(new State(ny, nx, cur.dist + 1, cur.block + 1));
                    visit[ny][nx][cur.block + 1] = true;
                }
            }
        }

        System.out.println(answer);
    }

    static class State {
        int y, x, dist, block;

        public State(int y, int x, int dist, int block) {
            this.y = y;
            this.x = x;
            this.dist = dist;
            this.block = block;
        }
    }
}
