public class Main {
    public static void main(String[] args) {
        HelpDeskStation deskA = new HelpDeskStation("Desk A");
        HelpDeskStation deskB = new HelpDeskStation("Desk B");
        HelpDeskStation deskC = new HelpDeskStation("Desk C");

        OnlineMonitor monitor = new OnlineMonitor();

        // Normal issuance across stations
        deskA.issueNextNumber(); // 1
        deskB.issueNextNumber(); // 2
        deskC.issueNextNumber(); // 3
        monitor.display();

        // Reset scenario (e.g., reorganization/technical issue)
        deskB.resetQueue(100);
        monitor.display();

        // Continue issuing after reset
        deskA.issueNextNumber(); // 101
        deskC.issueNextNumber(); // 102
        monitor.display();

        // Any station can read current without issuing
        deskB.readCurrent();
    }
}