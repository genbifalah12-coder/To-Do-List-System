import java.util.ArrayList;
import java.util.Comparator;

public class Sorting {
    // Merge sort (rekursif) untuk Task berdasarkan Comparator
    // Complexity: O(n log n) time, O(n) space
    public static ArrayList<Task> mergeSort(ArrayList<Task> list, Comparator<Task> cmp) {
        if (list.size() <= 1) return list;
        int mid = list.size() / 2;
        ArrayList<Task> left = new ArrayList<>(list.subList(0, mid));
        ArrayList<Task> right = new ArrayList<>(list.subList(mid, list.size()));

        left = mergeSort(left, cmp); // rekursif
        right = mergeSort(right, cmp); // rekursif

        return merge(left, right, cmp);
    }

    private static ArrayList<Task> merge(ArrayList<Task> a, ArrayList<Task> b, Comparator<Task> cmp) {
        ArrayList<Task> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            if (cmp.compare(a.get(i), b.get(j)) <= 0) {
                res.add(a.get(i++));
            } else {
                res.add(b.get(j++));
            }
        }
        while (i < a.size()) res.add(a.get(i++));
        while (j < b.size()) res.add(b.get(j++));
        return res;
    }
}
