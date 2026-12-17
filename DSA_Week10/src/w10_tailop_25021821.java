
import java.util.Scanner;

public class w10_tailop_25021821 {
    static int[] findMaxMin(int[] a, int left, int right) {
        if (left == right) {
            return new int[]{a[left], a[left]};
        }

        int mid = (left + right) / 2;

        int[] L = findMaxMin(a, left, mid);
        int[] R = findMaxMin(a, mid + 1, right);

        int max = Math.max(L[0], R[0]);
        int min = Math.min(L[1], R[1]);

        return new int[]{max, min};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap n: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("n phai lon hon 0");
            sc.close();
            return;
        }

        int[] a = new int[n];

        System.out.println("Nhap cac phan tu:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int[] result = findMaxMin(a, 0, n - 1);

        System.out.println("Max = " + result[0]);
        System.out.println("Min = " + result[1]);

        sc.close();
    }
}
