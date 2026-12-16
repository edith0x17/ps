import java.io.*;
import java.util.*;

public class Main {
    static int n, k;
    static int[] visited = new int[200_004];
    static int[] cnt = new int[200_004];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        System.out.println(bfs());
        System.out.println(cnt[k]);
    }

    private static int bfs() {
        Queue<Integer> q = new ArrayDeque<>();

        visited[n] = 1;
        cnt[n] = 1;
        q.offer(n);
        while (!q.isEmpty()) {
            int cur = q.poll();
            if (cur == k) return visited[k] - 1;
            int[] tmp = new int[]{cur - 1, cur + 1, cur * 2};
            for (int i = 0; i < 3; i++) {
                int ncur = tmp[i];
                if (ncur < 0 || ncur > 200_000) continue;
                if (visited[ncur] == 0) {
                    visited[ncur] = visited[cur] + 1;
                    cnt[ncur] = cnt[cur];
                    q.offer(ncur);
                }
                else if (visited[ncur] == visited[cur] + 1) {
                    cnt[ncur] += cnt[cur];
                }
            }
        }
        return -1;
    }
}