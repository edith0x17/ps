import java.io.*;
import java.util.*;

public class Main {
    static int[][] attacks = {
            {9, 3, 1},
            {9, 1, 3},
            {3, 9, 1},
            {3, 1, 9},
            {1, 9, 3},
            {1, 3, 9}
    };

    static int n;
    static int[] a = new int[3];
    static int ans;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }
        go();
        System.out.println(ans);
    }

    static void go() {
        int[][][] visited = new int[61][61][61];
        Queue<int[]> q = new ArrayDeque<>();

        visited[a[0]][a[1]][a[2]] = 1;
        q.offer(new int[]{a[0], a[1], a[2]});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int x = cur[0];
            int y = cur[1];
            int z = cur[2];
            if (x == 0 && y == 0 && z == 0) {
                ans = visited[x][y][z] - 1;
                return;
            }
            for (int i = 0; i < attacks.length; i++) {
                int nx = Math.max(0, x - attacks[i][0]);
                int ny = Math.max(0, y - attacks[i][1]);
                int nz = Math.max(0, z - attacks[i][2]);

                if (visited[nx][ny][nz] != 0) continue;
                
                visited[nx][ny][nz] = visited[x][y][z] + 1;
                q.offer(new int[]{nx, ny, nz});
            }
        }
    }
}