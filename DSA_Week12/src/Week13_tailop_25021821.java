import java.util.Scanner;

public class Week13_tailop_25021821 {

    static int n, m;
    static int[][] a;

    public static int dfs(int i, int j) {

        if (i < 0 || i >= n ||
                j < 0 || j >= m ||
                a[i][j] == 0) {
            return 0;
        }

        a[i][j] = 0;

        int count = 1;

        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {

                if (x != 0 || y != 0) {
                    count += dfs(i + x, j + y);
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        n = sc.nextInt();
        m = sc.nextInt();

        a = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        int max = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (a[i][j] == 1) {
                    int count = dfs(i, j);
                    max = Math.max(max, count);
                }
            }
        }

        System.out.println(max);

        sc.close();
    }
}