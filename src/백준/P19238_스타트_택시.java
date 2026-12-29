package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.StringTokenizer;

public class P19238_스타트_택시 {
    static int N, M, fuel, taxiY, taxiX;
    static int[][] map;
    static Passenger[][] passengers;
    static int[] dy = {0, 0, 1, -1};
    static int[] dx = {1, -1, 0, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        fuel = Integer.parseInt(st.nextToken());
        map = new int[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        st = new StringTokenizer(br.readLine());
        taxiY = Integer.parseInt(st.nextToken()) - 1;
        taxiX = Integer.parseInt(st.nextToken()) - 1;

        passengers = new Passenger[N][N];

        for (int i = 0; i < M; i++) {
            // passenger
            st = new StringTokenizer(br.readLine());
            int ay = Integer.parseInt(st.nextToken()) - 1;
            int ax = Integer.parseInt(st.nextToken()) - 1;
            int by = Integer.parseInt(st.nextToken()) - 1;
            int bx = Integer.parseInt(st.nextToken()) - 1;

            passengers[ay][ax] = new Passenger(by, bx);
        }

        for (int i = 0; i < M; i++) {
            // taxiY, X 에서 가장 가까운 승객 찾기
            Target target = findPassenger(taxiY, taxiX);

            // 가능?
            if (target == null || target.dist > fuel) {
                System.out.println(-1);
                return;
            }

            fuel -= target.dist;
            taxiY = target.y;
            taxiX = target.x;

            Passenger passenger = passengers[taxiY][taxiX];
            passengers[taxiY][taxiX] = null;

            // 승객 목적지 이동
            int[][] dist = bfs(taxiY, taxiX);
            int moveDist = dist[passenger.ey][passenger.ex];

            // 가능?
            if (moveDist == -1 || moveDist > fuel) {
                System.out.println(-1);
                return;
            }

            fuel += moveDist;
            taxiY = passenger.ey;
            taxiX = passenger.ex;
        }

        System.out.println(fuel);
    }

    static Target findPassenger(int y, int x) {
        int[][] dist = bfs(y, x);

        Target target = null;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (passengers[i][j] == null || dist[i][j] == -1) {
                    continue;
                }

                if (target == null || target.dist > dist[i][j]) {
                    target = new Target(i, j, dist[i][j]);
                }
            }
        }

        return target;
    }

    static int[][] bfs(int sy, int sx) {
        int[][] dist = new int[N][N];

        for (int i = 0; i < N; i++) {
            Arrays.fill(dist[i], -1);
        }

        ArrayDeque<Node> queue = new ArrayDeque<>();
        queue.offer(new Node(sy, sx));
        dist[sy][sx] = 0;

        while (!queue.isEmpty()) {
            Node cur = queue.poll();

            for (int d = 0; d < 4; d++) {
                int ny = cur.y + dy[d];
                int nx = cur.x + dx[d];

                if (ny < 0 || nx < 0 || ny >= N || nx >= N) {
                    continue;
                }

                if (map[ny][nx] == 1 || dist[ny][nx] != -1) {
                    continue;
                }

                dist[ny][nx] = dist[cur.y][cur.x] + 1;
                queue.offer(new Node(ny, nx));
            }
        }

        return dist;
    }

    private static class Passenger {
        int ey, ex;

        public Passenger(int ey, int ex) {
            this.ey = ey;
            this.ex = ex;
        }
    }

    static class Target {
        int y, x, dist;

        public Target(int y, int x, int dist) {
            this.y = y;
            this.x = x;
            this.dist = dist;
        }
    }

    private static class Node {
        int y, x;

        public Node(int y, int x) {
            this.y = y;
            this.x = x;
        }
    }
}
