import java.util.*;

public class Week13_tailop_25021821_2 {

    public static int[] bfs(
            List<List<Integer>> adj, int n, int s) {

        int[] dist = new int[n + 1];

        Arrays.fill(dist, -1);

        Queue<Integer> queue = new LinkedList<>();

        dist[s] = 0;
        queue.offer(s);

        while (!queue.isEmpty()) {

            int u = queue.poll();

            for (int v : adj.get(u)) {
                if (dist[v] == -1) {

                    dist[v] = dist[u] + 6;

                    queue.offer(v);
                }
            }
        }

        return dist;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int q = sc.nextInt();

        while (q-- > 0) {

            int n = sc.nextInt();
            int m = sc.nextInt();

            List<List<Integer>> adj = new ArrayList<>();

            for (int i = 0; i <= n; i++) {
                adj.add(new ArrayList<>());
            }

            for (int i = 0; i < m; i++) {

                int u = sc.nextInt();
                int v = sc.nextInt();

                adj.get(u).add(v);
                adj.get(v).add(u);
            }

            int s = sc.nextInt();

            int[] dist = bfs(adj, n, s);

            for (int i = 1; i <= n; i++) {
                if (i != s) {
                    System.out.print(dist[i] + " ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}