package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.management.BufferPoolMXBean;
import java.util.Arrays;
import java.util.StringTokenizer;

public class P25634_전구_상태_뒤집기 {
    static void main() throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        int[] B = new int[N];
        for (int i = 0; i < N; i++) {
            B[i] = Integer.parseInt(st.nextToken());
        }

        // 현재 상태
        int sum = 0;
        for (int i = 0; i < N; i++) {
            sum += B[i] == 1 ? A[i] : 0;
        }

        // 연속한 구간을 선택해서 1번 상태를 뒤집어야한다.
        // 뒤집었을때 변화량
        int[] v = new int[N];
        for (int i = 0; i < N; i++) {
            v[i] = B[i] == 1 ? -A[i] : A[i];
        }

        // 변화량 합이 가장 큰 거를 찾기
        int[] dp = new int[N];
        // 무조건 1개는 변해야함.
        dp[0] = v[0];
        int max = dp[0];
        for (int i = 1; i < N; i++) {
            dp[i] = Math.max(v[i], dp[i - 1] + v[i]);
            max = Math.max(max, dp[i]);
        }

        System.out.println(sum + max);
    }
}
