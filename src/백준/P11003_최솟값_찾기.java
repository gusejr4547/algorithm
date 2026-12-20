package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class P11003_최솟값_찾기 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int L = Integer.parseInt(st.nextToken());
        int[] A = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        StringBuilder sb = new StringBuilder();
        ArrayDeque<Num> deque = new ArrayDeque<>();

        // 초기 L개 넣기
        for (int i = 0; i < L; i++) {
            // 더 큰 값은 지우기
            while (!deque.isEmpty() && deque.peekLast().v >= A[i]) {
                deque.pollLast();
            }
            deque.offerLast(new Num(i, A[i]));

            // 최소값 기록
            sb.append(deque.peekFirst().v).append(' ');
        }

        // 다음 부터는 앞에건 지우고 뒤에꺼 넣기
        for (int i = L; i < N; i++) {
            int prev = i - L;
            // 가장 앞에꺼 idx가 prev랑 같으면 지우기
            if(!deque.isEmpty() && deque.peekFirst().idx == prev){
                deque.pollFirst();
            }
            // 뒤에 넣는데 더 큰 값은 지우기
            while (!deque.isEmpty() && deque.peekLast().v >= A[i]) {
                deque.pollLast();
            }
            deque.offerLast(new Num(i, A[i]));

            // 최소값 기록
            sb.append(deque.peekFirst().v).append(' ');
        }

        System.out.println(sb.toString());
    }

    private static class Num {
        int idx, v;

        public Num(int idx, int v) {
            this.idx = idx;
            this.v = v;
        }
    }
}
