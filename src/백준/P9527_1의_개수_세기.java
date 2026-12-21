package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class P9527_1의_개수_세기 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        long A = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());

        // A <= B <= 10^16
        // bit에서 각 자리에 1이 나타나는 규칙
        // 0자리 01 반복
        // 1 -> 0011 반복
        // 2 -> 00001111 반복

        System.out.println(count(B) - count(A - 1));
    }

    private static long count(long x) {
        long result = 0;
        long total = x + 1;

        for (long bit = 1; bit <= x; bit <<= 1) {
            long cycle = bit * 2;

            long a = total / cycle;
            long b = total % cycle;

            // 완전한 주기에서 등장하는 1의 개수
            result += a * bit;

            // 남은 구간에서 등장하는 1의 개수
            result += Math.max(0L, b - bit);
        }

        return result;
    }
}
