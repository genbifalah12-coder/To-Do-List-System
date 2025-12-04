Project: To-Do List - Priority Queue (Proyek Mata Kuliah Algoritma & Struktur Data)

Deskripsi
- Aplikasi manajemen tugas mahasiswa menggunakan priority queue (min-heap).
- Fitur: tambah tugas, ambil & hapus tugas prioritas tertinggi, tampilkan daftar, sorting (merge sort), searching (binary search rekursif).

Struktur Data & Algoritma yang diterapkan
- Struktur data utama: Min-Heap (array-backed) di `PrioritasQueueTask`.
  - Operasi: `insert` O(log n), `remove` O(log n), `getAll` O(1).
- Sorting: Merge Sort (rekursif) di `Sorting.mergeSort`.
  - Kompleksitas waktu: O(n log n), ruang O(n).
- Searching: Binary Search rekursif di `Search.binarySearchByTitle`.
  - Syarat: daftar harus diurutkan berdasarkan `title`.
  - Kompleksitas waktu: O(log n).
- Rekursi: digunakan pada `mergeSort` (pemisahan) dan `binarySearchByTitle` (pencarian rekursif).

File utama
- `src/Task.java` - model Task.
- `src/PrioritasQueueTask.java` - implementasi min-heap priority queue.
- `src/Sorting.java` - implementasi merge sort (rekursif).
- `src/Search.java` - implementasi binary search rekursif.
- `src/Main.java` - demo interaktif CLI.