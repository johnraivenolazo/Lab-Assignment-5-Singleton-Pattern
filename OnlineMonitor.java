public class OnlineMonitor {
    private final QueueManager qm = QueueManager.getInstance();

    public int getCurrentNumber() {
        return qm.getCurrent();
    }

    // Simulate a live display update (polling).
    public void display() {
        System.out.printf("[Monitor] Current queue number: %d%n", getCurrentNumber());
    }
}
