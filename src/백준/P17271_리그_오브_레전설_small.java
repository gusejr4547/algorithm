package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class P17271_리그_오브_레전설_small {
    static int MOD = 1_000_000_007;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        long[] dp = new long[N + 1];
        dp[0] = 1;

        for (int i = 1; i <= N; i++) {
            // A 사용
            if (i - 1 >= 0) {
                dp[i] = (dp[i] + dp[i - 1]) % MOD;
            }
            // B 사용
            if (i - M >= 0) {
                dp[i] = (dp[i] + dp[i - M]) % MOD;
            }
        }

        System.out.println(dp[N]);
    }
}
