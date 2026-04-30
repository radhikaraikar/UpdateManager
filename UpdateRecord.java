import java.util.Date;

public class UpdateRecord {
    private Version fromVersion;
    private Version toVersion;
    private Date updateDate;
    private boolean success;

    public UpdateRecord(Version fromVersion, Version toVersion, boolean success) {
        this.fromVersion = fromVersion;
        this.toVersion = toVersion;
        this.updateDate = new Date();
        this.success = success;
    }

    public Version getFromVersion() { return fromVersion; }
    public Version getToVersion() { return toVersion; }
    public Date getUpdateDate() { return updateDate; }
    public boolean isSuccess() { return success; }

    @Override
    public String toString() {
        return String.format("[%s] %s -> %s | Status: %s",
                updateDate,
                fromVersion,
                toVersion,
                success ? "SUCCESS" : "FAILED");
    }
}