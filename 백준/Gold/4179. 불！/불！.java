import java.io.*;
import java.util.*;

public class Main {
    static int[] dx = {-1, 0, 1, 0};
    static int[] dy = {0, 1, 0, -1};
    static int r, c;
    static int[][] a, visitedj, visitedf;
    static int jx, jy;
    static ArrayList<int[]> fires = new ArrayList<>();
    static int ans;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        r = Integer.parseInt(st.nextToken());
        c = Integer.parseInt(st.nextToken());
        a = new int[r][c];
        visitedj = new int[r][c];
        visitedf = new int[r][c];
        for (int i = 0; i < r; i++) {
            String s = br.readLine();
            for (int j = 0; j < c; j++) {
                if (s.charAt(j) == '#') a[i][j] = 999;
                else if (s.charAt(j) == 'J') {
                    a[i][j] = 0;
                    jx = i;
                    jy = j;
                } else if (s.charAt(j) == 'F') { // n >= 2
                    a[i][j] = 2;
                    fires.add(new int[]{i, j});
                } else a[i][j] = 0;
            }
        }
        // j한번 f한번
        Queue<int[]> q = new ArrayDeque<>();
        for (int[] cur : fires) {
            visitedf[cur[0]][cur[1]] = 1;
            q.offer(new int[]{cur[0], cur[1]});
        }
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i = 0; i < 4; i++) {
                int nx = cur[0] + dx[i];
                int ny = cur[1] + dy[i];
                if (nx < 0 || nx >= r || ny < 0 || ny >= c) continue;
                if (visitedf[nx][ny] != 0) continue;
                if (a[nx][ny] == 999) continue;
                visitedf[nx][ny] = visitedf[cur[0]][cur[1]] + 1;
                q.offer(new int[]{nx, ny});
            }
        }
        q = new ArrayDeque<>();
        visitedj[jx][jy] = 1;
        q.offer(new int[]{jx, jy});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int i = 0; i < 4; i++) {
                int nx = cur[0] + dx[i];
                int ny = cur[1] + dy[i];
                if (nx < 0 || nx >= r || ny < 0 || ny >= c) {
                    System.out.println(visitedj[cur[0]][cur[1]]);
                    return;
                }
                if (visitedj[nx][ny] != 0) continue;
                if (a[nx][ny] == 999) continue;
                if (visitedf[nx][ny] != 0 &&
                        visitedf[nx][ny] <= visitedj[cur[0]][cur[1]] + 1) continue;
                visitedj[nx][ny] = visitedj[cur[0]][cur[1]] + 1;
                q.offer(new int[]{nx, ny});
            }
        }
        System.out.println("IMPOSSIBLE");
    }
}