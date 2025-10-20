import java.util.concurrent.atomic.AtomicInteger;

public final class QueueManager {
    private static volatile QueueManager INSTANCE;

    // Atomic to ensure thread-safe increments/resets.
    private final AtomicInteger currentNumber = new AtomicInteger(0);

    private QueueManager() {}

    public static QueueManager getInstance() {
        if (INSTANCE == null) {
            synchronized (QueueManager.class) {
                if (INSTANCE == null) {
                    INSTANCE = new QueueManager();
                }
            }
        }
        return INSTANCE;
    }

    // Issue next queue number (shared across all stations).
    public int next() {
        return currentNumber.incrementAndGet();
    }

    // Read the current queue number (for monitoring).
    public int getCurrent() {
        return currentNumber.get();
    }

    // Reset the queue to a specific number (e.g., reorganization/technical issues).
    public void resetTo(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Queue number cannot be negative.");
        }
        currentNumber.set(number);
    }
}
