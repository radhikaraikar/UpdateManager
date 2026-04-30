import java.util.*;

public class UpdateManager {

    private Version currentVersion;
    private List<UpdateRecord> history = new ArrayList<>();

    public UpdateManager(Version version) {
        this.currentVersion = version;
        System.out.println("UpdateManager initialised. Current version: " + version);
    }

    public Version checkForUpdates() {
        System.out.println("\nChecking for updates...");
        Version latest = new Version(2, 1, 0);

        if (currentVersion.isOlderThan(latest)) {
            System.out.println("Update available: " + latest);
        } else {
            System.out.println("Already up to date");
        }
        return latest;
    }

    public boolean downloadUpdate(Version v) {
        System.out.println("\nDownloading " + v);
        for (int i = 20; i <= 100; i += 20) {
            System.out.println("Progress: " + i + "%");
        }
        return true;
    }

    public void installUpdate(Version v) {
        System.out.println("\nInstalling " + v);
        history.add(new UpdateRecord(currentVersion, v, true));
        currentVersion = v;
        System.out.println("Installation successful");
    }

    public void performUpdate() {
        Version latest = checkForUpdates();
        if (currentVersion.isOlderThan(latest)) {
            if (downloadUpdate(latest)) {
                installUpdate(latest);
            }
        }
    }

    public void displayUpdateHistory() {
        System.out.println("\nUpdate History:");
        for (UpdateRecord r : history) {
            System.out.println(r);
        }
    }

    public void displayCurrentVersionStatus() {
        System.out.println("\nCurrent Version: " + currentVersion);
    }
}