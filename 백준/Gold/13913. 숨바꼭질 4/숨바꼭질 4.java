import java.io.*;
import java.util.*;

public class Main {
    static int n, k;
    static int[] visited = new int[200_004];
    static int[] cnt = new int[200_004];
    static int[] parent = new int[200_004];

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        k = Integer.parseInt(st.nextToken());
        System.out.println(bfs());
        ArrayList<Integer> list = new ArrayList<>();
        int cur = k;
        while (cur != n) {
            list.add(cur);
            cur = parent[cur];
        }
        list.add(n);
        Collections.reverse(list);
        for (int x : list) {
            System.out.print(x + " ");
        }
    }

    static int bfs() {
        Queue<Integer> q = new ArrayDeque<>();

        visited[n] = 1;
        cnt[n] = 1;
        q.offer(n);
        while (!q.isEmpty()) {
            int here = q.poll();
            if (here == k) {
                return visited[k] - 1;
            }
            int[] a = new int[]{here - 1, here + 1, here * 2};
            for (int i = 0; i < 3; i++) {
                int there = a[i];
                if (there < 0 || there > 200_000) continue;
                if (visited[there] == 0) {
                    visited[there] = visited[here] + 1;
                    cnt[there] = cnt[here];
                    parent[there] = here;
                    q.offer(there);
                } else if (visited[there] == visited[here] + 1) {
                    cnt[there] += cnt[here];
                }
            }
        }
        return -1;
    }
}