import java.util.ArrayList;

public class Search {
    // Rekursif binary search pada list Task yang sudah diurutkan berdasarkan title
    // Mengembalikan index jika ditemukan, -1 jika tidak
    // Complexity: O(log n)
    public static int binarySearchByTitle(ArrayList<Task> list, String target) {
        return binarySearchByTitle(list, target, 0, list.size() - 1);
    }

    private static int binarySearchByTitle(ArrayList<Task> list, String target, int low, int high) {
        if (low > high) return -1;
        int mid = low + (high - low) / 2;
        int cmp = list.get(mid).getTitle().compareToIgnoreCase(target);
        if (cmp == 0) return mid;
        else if (cmp < 0) return binarySearchByTitle(list, target, mid + 1, high);
        else return binarySearchByTitle(list, target, low, mid - 1);
    }
}
