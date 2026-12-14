public class DownloadManager {
    private CircularArrayQueue<Download> downloadQueue;
    private int pendingMb;

    public DownloadManager() {
        this.downloadQueue = new CircularArrayQueue<>();
        this.pendingMb = 0;
    }

    public void add(Download download) {
        if (download == null) {
            throw new IllegalArgumentException("İndirme nesnesi null olamaz.");
        }
        downloadQueue.enqueue(download);
        pendingMb += download.getSizeMb();
    }

    public void processNext() {
        if (downloadQueue.isEmpty()) {
            System.out.println("Bekleyen indirme yok.");
            return;
        }
        Download completed = downloadQueue.dequeue();
        pendingMb -= completed.getSizeMb();
        System.out.println(completed.getFileName() + " indirildi (" + completed.getSizeMb() + " MB)");
    }

    public int getPendingMb() {
        return pendingMb;
    }

    public void printState() {
        System.out.println("Kuyruk: " + downloadQueue
                + " | Boyut: " + downloadQueue.size()
                + " | Kapasite: " + downloadQueue.capacity()
                + " | Bekleyen: " + pendingMb + " MB");
    }
}