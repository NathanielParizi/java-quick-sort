import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

public final class QuickSort {
    private static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    public static void sort(int[] a) {
        sort(a, 0, a.length);
    }

    private static void sort(int[] a, int from, int to) {
        while (to - from > 1) {
            int pivot = a[ThreadLocalRandom.current().nextInt(from, to)];
            int less = from;
            int scan = from;
            int greater = to;
            while (scan < greater) {
                if (a[scan] < pivot) swap(a, less++, scan++);
                else if (a[scan] > pivot) swap(a, scan, --greater);
                else scan++;
            }
            // Recurse on the smaller partition to bound call-stack depth.
            if (less - from < to - greater) {
                sort(a, from, less);
                from = greater;
            } else {
                sort(a, greater, to);
                to = less;
            }
        }
    }

    public static void main(String[] args) {
        int[] values = {5, -2, 4, 4, 0};
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
