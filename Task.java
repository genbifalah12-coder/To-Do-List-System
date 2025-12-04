public class Task implements Comparable<Task> {
    private String id;
    private String title;
    private String description;
    public int prioritas; // smaller value = higher priority
    private String mahasiswa; // nama atau NIM

    public Task(String id, String title, String description, int prioritas, String mahasiswa) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.prioritas = prioritas;
        this.mahasiswa = mahasiswa;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getPrioritas() { return prioritas; }
    public String getMahasiswa() { return mahasiswa; }

    @Override
    public int compareTo(Task other) {
        return Integer.compare(this.prioritas, other.prioritas);
    }

    @Override
    public String toString() {
        return String.format("[id=%s] %s (prioritas=%d) by %s - %s",
                id, title, prioritas, mahasiswa, description);
    }
}
