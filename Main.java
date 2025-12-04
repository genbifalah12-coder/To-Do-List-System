import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PrioritasQueueTask pq = new PrioritasQueueTask();

        // sample data
        pq.insert(new Task("T1", "Daftar Ulang", "Urutkan daftar ulang mahasiswa", 2, "Aisyah"));
        pq.insert(new Task("T2", "Pengumpulan Tugas", "Deadline tugas algoritma", 1, "Budi"));
        pq.insert(new Task("T3", "Pembayaran UKT", "Cek status pembayaran", 4, "Citra"));
        pq.insert(new Task("T4", "Sidang Proposal", "Persiapan sidang", 3, "Dedi"));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== To-Do List (Priority Queue) - Demo ===");
            System.out.println("1. List semua tugas (heap order)");
            System.out.println("2. Ambil dan hapus tugas prioritas tertinggi");
            System.out.println("3. Tampilkan daftar terurut berdasarkan prioritas (merge sort)");
            System.out.println("4. Tampilkan daftar terurut berdasarkan title (merge sort)");
            System.out.println("5. Cari tugas berdasarkan title (binary search, rekursif)");
            System.out.println("6. Tambah tugas baru");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    listHeap(pq);
                    break;
                case "2":
                    Task t = pq.remove();
                    if (t == null) System.out.println("Heap kosong.");
                    else System.out.println("Dihapus: " + t);
                    break;
                case "3":
                    sortByPriority(pq);
                    break;
                case "4":
                    sortByTitle(pq);
                    break;
                case "5":
                    System.out.print("Masukkan title yang dicari: ");
                    String target = sc.nextLine().trim();
                    searchByTitle(pq, target);
                    break;
                case "6":
                    System.out.print("id: ");
                    String id = sc.nextLine().trim();
                    System.out.print("title: ");
                    String title = sc.nextLine().trim();
                    System.out.print("description: ");
                    String desc = sc.nextLine().trim();
                    System.out.print("prioritas (angka, lebih kecil = lebih penting): ");
                    int p = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("mahasiswa: ");
                    String mhs = sc.nextLine().trim();
                    pq.insert(new Task(id, title, desc, p, mhs));
                    System.out.println("Tugas ditambahkan.");
                    break;
                case "0":
                    System.out.println("Keluar.");
                    sc.close();
                    return;
                default:
                    System.out.println("Pilihan tidak dikenali.");
            }
        }
    }

    private static void listHeap(PrioritasQueueTask pq) {
        ArrayList<Task> all = pq.getAll();
        if (all.isEmpty()) {
            System.out.println("Tidak ada tugas.");
            return;
        }
        System.out.println("(Heap internal order, bukan sorted list)");
        for (Task t : all) System.out.println(t);
    }

    private static void sortByPriority(PrioritasQueueTask pq) {
        ArrayList<Task> copy = new ArrayList<>(pq.getAll());
        ArrayList<Task> sorted = Sorting.mergeSort(copy, Comparator.comparingInt(Task::getPrioritas));
        System.out.println("Daftar terurut berdasarkan prioritas (kecil = penting):");
        for (Task t : sorted) System.out.println(t);
    }

    private static void sortByTitle(PrioritasQueueTask pq) {
        ArrayList<Task> copy = new ArrayList<>(pq.getAll());
        ArrayList<Task> sorted = Sorting.mergeSort(copy, Comparator.comparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER));
        System.out.println("Daftar terurut berdasarkan title:");
        for (Task t : sorted) System.out.println(t);
    }

    private static void searchByTitle(PrioritasQueueTask pq, String target) {
        ArrayList<Task> copy = new ArrayList<>(pq.getAll());
        ArrayList<Task> sorted = Sorting.mergeSort(copy, Comparator.comparing(Task::getTitle, String.CASE_INSENSITIVE_ORDER));
        int idx = Search.binarySearchByTitle(sorted, target);
        if (idx == -1) System.out.println("Tugas dengan title '" + target + "' tidak ditemukan.");
        else System.out.println("Ditemukan: " + sorted.get(idx));
    }
}
