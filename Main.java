public class Main {
    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println(" JAVA UPDATE MANAGER - DEMO ");
        System.out.println("====================================");

        Version installedVersion = new Version(1, 0, 0);
        UpdateManager manager = new UpdateManager(installedVersion);

        manager.performUpdate();
        manager.displayUpdateHistory();
        manager.displayCurrentVersionStatus();
    }
}