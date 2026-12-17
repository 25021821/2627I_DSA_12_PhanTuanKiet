import java.util.*;

public class w7_tailop_25021821 {

    public static List<Double> runningMedian(List<Integer> a) {

        PriorityQueue<Integer> lower =
                new PriorityQueue<>(Collections.reverseOrder());

        PriorityQueue<Integer> upper =
                new PriorityQueue<>();

        List<Double> result = new ArrayList<>();

        for (int x : a) {

            if (lower.isEmpty() || x <= lower.peek()) {
                lower.add(x);
            } else {
                upper.add(x);
            }

            if (lower.size() > upper.size() + 1) {
                upper.add(lower.poll());
            }
            else if (upper.size() > lower.size()) {
                lower.add(upper.poll());
            }

            double median;

            if (lower.size() == upper.size()) {
                median = ((long) lower.peek()
                        + upper.peek()) / 2.0;
            } else {
                median = lower.peek();
            }

            result.add(median);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Integer> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            a.add(sc.nextInt());
        }

        List<Double> medians = runningMedian(a);

        for (double median : medians) {
            System.out.printf(Locale.US, "%.1f%n", median);
        }

        sc.close();
    }
}
