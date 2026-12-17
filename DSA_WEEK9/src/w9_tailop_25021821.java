
public class w9_tailop_25021821 {

    static int n;
    static int[] conTruong;
    static int[] emLienKe;

    static int timConTruong(int x) {
        return conTruong[x];
    }

    static int timEmLienKe(int x) {
        return emLienKe[x];
    }

    static int timBo(int x) {
        for (int i = 1; i <= n; i++) {
            int child = conTruong[i];

            while (child != -1) {
                if (child == x) {
                    return i;
                }
                child = emLienKe[child];
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        conTruong = new int[]{
                -1, 2, 5, -1, 7, -1, -1, -1
        };

        emLienKe = new int[]{
                -1, -1, 3, 4, -1, 6, -1, -1
        };

        n = conTruong.length - 1;

        System.out.println(
                "Nút\tBố\tCon tưởng\tEm liền kề"
        );

        for (int i = 1; i <= n; i++) {
            System.out.println(
                    i + "\t" +
                            timBo(i) + "\t" +
                            timConTruong(i) + "\t\t" +
                            timEmLienKe(i)
            );
        }
    }
}
