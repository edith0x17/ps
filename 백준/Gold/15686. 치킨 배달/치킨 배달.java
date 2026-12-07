import java.io.*;
import java.util.*;

public class Main {
    static int n, m;
    static int[][] a;
    static ArrayList<int[]> adj_h = new ArrayList<>();
    static ArrayList<int[]> adj_c = new ArrayList<>();
    static int[] ret;
    static int ans = Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        a = new int[n][n];
        ret = new int[m];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                a[i][j] = Integer.parseInt(st.nextToken());
                if (a[i][j] == 1) adj_h.add(new int[]{i, j});
                else if (a[i][j] == 2) adj_c.add(new int[]{i, j});
            }
        }
        combi(0, 0);
        System.out.println(ans);
    }

    static void combi(int depth, int start) {
        if (depth == m) {
            // logic
            go();
            return;
        }
        for (int i = start; i < adj_c.size(); i++) {
            ret[depth] = i;
            combi(depth + 1, i + 1);
        }
    }

    static void go() {
        int sum = 0;
        for (int i = 0; i < adj_h.size(); i++) {
            int tmp = Integer.MAX_VALUE;
            for (int j = 0; j < ret.length; j++) {
                int[] start = adj_h.get(i);
                int[] end = adj_c.get(ret[j]);
                int len = Math.abs(start[0] - end[0]) + Math.abs(start[1] - end[1]);
                tmp = Math.min(tmp, len);
            }
            sum += tmp;
        }
        ans = Math.min(ans, sum);
    }
}