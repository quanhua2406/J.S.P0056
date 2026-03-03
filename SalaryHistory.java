package objects;

/**
 * Records a salary change event for a worker.
 * Uses composition (HAS-A Worker) instead of inheritance (IS-A Worker)
 * because a salary history record is NOT a worker.
 */
public class SalaryHistory implements Comparable<SalaryHistory> {

    // Composition: SalaryHistory HAS-A Worker snapshot
    private final String workerId;
    private final String workerName;
    private final int    workerAge;
    private final String workerLocation;

    private final int    oldSalary;
    private final int    newSalary;
    private final String status;   // "UP" or "DOWN"
    private final String date;     // dd/MM/yyyy

    public SalaryHistory(String status, String date,
                         Worker worker, int oldSalary, int newSalary) {
        this.status          = status;
        this.date            = date;
        this.workerId        = worker.getId();
        this.workerName      = worker.getName();
        this.workerAge       = worker.getAge();
        this.workerLocation  = worker.getWorkLocation();
        this.oldSalary       = oldSalary;
        this.newSalary       = newSalary;
    }

    // ── Getters ──────────────────────────────────────────────────────────────

    public String getWorkerId()       { return workerId; }
    public String getWorkerName()     { return workerName; }
    public int    getWorkerAge()      { return workerAge; }
    public String getWorkerLocation() { return workerLocation; }
    public int    getOldSalary()      { return oldSalary; }
    public int    getNewSalary()      { return newSalary; }
    public String getStatus()         { return status; }
    public String getDate()           { return date; }

    // ── Sorting: by date ascending ────────────────────────────────────────────
    @Override
    public int compareTo(SalaryHistory other) {
        return this.date.compareTo(other.date);
    }

    @Override
    public String toString() {
        return String.format(
            "[%s] %s | ID: %-10s | Name: %-20s | Age: %2d | Old Salary: %,8d -> New Salary: %,8d",
            status, date, workerId, workerName, workerAge, oldSalary, newSalary
        );
    }
}
