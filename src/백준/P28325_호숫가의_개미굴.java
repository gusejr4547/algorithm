package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class P28325_호숫가의_개미굴 {
    // 1부터 N까지 원형으로
    // C[i] 는 i번째 방의 쪽방 개수
    // 각 방에는 한마리의 개미가 살 수 있다
    // 통로가 직접 연결하는 두 곳 중 최대 한 곳에만 개미가 살고 있다.
    // 최대 개미 개수?

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long[] C = new long[N + 1];
        for (int i = 1; i <= N; i++) {
            C[i] = Long.parseLong(st.nextToken());
        }

        long answer = 0;

        // 1번 배치
        long[][] dp = new long[N + 1][2];
        dp[1][0] = Long.MIN_VALUE;
        dp[1][1] = 1;
        for (int i = 2; i <= N; i++) {
            // i번에 넣는거
            dp[i][1] = dp[i - 1][0] + 1;
            // i번에 안넣는거
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1]) + C[i];
        }
        answer = dp[N][0];


        // 1번 배치 x
        dp = new long[N + 1][2];
        dp[1][0] = C[1];
        dp[1][1] = Long.MIN_VALUE;
        for (int i = 2; i <= N; i++) {
            // i번에 넣는거
            dp[i][1] = dp[i - 1][0] + 1;
            // i번에 안넣는거
            dp[i][0] = Math.max(dp[i - 1][0], dp[i - 1][1]) + C[i];
        }
        answer = Math.max(answer, Math.max(dp[N][0], dp[N][1]));

        System.out.println(answer);
    }
}
