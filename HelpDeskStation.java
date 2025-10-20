public class HelpDeskStation {
    private final String name;
    private final QueueManager qm = QueueManager.getInstance();

    public HelpDeskStation(String name) {
        this.name = name;
    }

    // Issue next number for a visiting individual.
    public int issueNextNumber() {
        int issued = qm.next();
        System.out.printf("[%s] Issued queue number: %d%n", name, issued);
        return issued;
    }

    // Optional: reset the centralized queue (admin-controlled).
    public void resetQueue(int toNumber) {
        qm.resetTo(toNumber);
        System.out.printf("[%s] Reset queue to: %d%n", name, toNumber);
    }

    public int readCurrent() {
        int current = qm.getCurrent();
        System.out.printf("[%s] Current queue number (read-only): %d%n", name, current);
        return current;
    }
}
