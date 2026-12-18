package 백준;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.StringTokenizer;

public class P27497_알파벳_블록 {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        ArrayDeque<Integer> stack = new ArrayDeque<>();
        ArrayDeque<Character> deque = new ArrayDeque<>();

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int o = Integer.parseInt(st.nextToken());
            if (o == 1) {
                char c = st.nextToken().charAt(0);
                deque.offerLast(c);
                stack.push(1);
            } else if (o == 2) {
                char c = st.nextToken().charAt(0);
                deque.offerFirst(c);
                stack.push(2);
            } else if (o == 3) {
                if (!stack.isEmpty()) {
                    int oo = stack.pop();
                    if (oo == 1) {
                        // 뒤에서 빼기
                        deque.pollLast();
                    } else {
                        // 앞에서 빼기
                        deque.pollFirst();
                    }
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        while (!deque.isEmpty()) {
            sb.append(deque.poll());
        }

        System.out.println(sb.length() == 0 ? "0" : sb.toString());
    }
}
