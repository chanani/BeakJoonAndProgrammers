import java.util.*;

class Main {
    private static int[] X = {0, 1, 0, -1};
    private static int[] Y = {1, 0, -1, 0};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[][] map = new int[n][m];
        for (int i = 0; i < n; i++) {
            String numbers = scanner.next();
            for(int j = 0; j < m; j++) {
                char number = numbers.charAt(j);
                map[i][j] = number - '0';
            }

        }

        Queue<int[]> queue = new ArrayDeque<>();
        boolean[][][] visited = new boolean[n][m][2];
        queue.offer(new int[]{0, 0, 1, 1});
        visited[0][0][0] = true;

        int answer = -1;

        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            int cx = cur[0];
            int cy = cur[1];
            int cc = cur[2];
            int blockCount = cur[3];

            if (cx == n - 1 && cy == m - 1) {
                answer = cc;
                break;
            }

            for (int i = 0; i < 4; i++) {
                int nx = cx + X[i];
                int ny = cy + Y[i];

                if (nx >= 0 && nx < n && ny >= 0 && ny < m) {
                    if (!visited[nx][ny][blockCount] && map[nx][ny] == 0) {
                        queue.offer(new int[]{nx, ny, cc + 1, blockCount});
                        visited[nx][ny][blockCount] = true;
                    } else if (!visited[nx][ny][1] && map[nx][ny] == 1) {
                        if(blockCount == 1) {
                            queue.offer(new int[]{nx, ny, cc + 1, 0});
                        }
                    }
                }
            }


        }

        System.out.println(answer);
    }
}