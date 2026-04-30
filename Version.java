public class Version {
    private int major;
    private int minor;
    private int patch;

    public Version(int major, int minor, int patch) {
        this.major = major;
        this.minor = minor;
        this.patch = patch;
    }

    // Returns true if THIS version is older than 'other'
    public boolean isOlderThan(Version other) {
        if (this.major != other.major) return this.major < other.major;
        if (this.minor != other.minor) return this.minor < other.minor;
        return this.patch < other.patch;
    }

    public int getMajor() { return major; }
    public int getMinor() { return minor; }
    public int getPatch() { return patch; }

    @Override
    public String toString() {
        return major + "." + minor + "." + patch;
    }
}