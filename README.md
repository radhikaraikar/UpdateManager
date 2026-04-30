# Java Update Manager

**USN:** 4AL23CS115 &nbsp;|&nbsp; **Name:** Radhika Maruti Raikar &nbsp;|&nbsp; **Lab:** OOP with Java

---

## 📌 Problem Statement

Develop a Java-based Update Manager that:
- Checks for application updates
- Downloads and installs updates if available
- Tracks update history
- Displays the current version status

---

## 🗂️ File Structure

```
UpdateManagerProject/
├── Version.java          # Encapsulates major.minor.patch versioning
├── UpdateRecord.java     # Stores a single update event (from, to, date, status)
├── UpdateManager.java    # Core logic: check → download → install
├── Main.java             # Driver / entry point
└── README.md
```

---

## ▶️ How to Compile and Run

```bash
# Step 1 – Compile all files
javac *.java

# Step 2 – Run the program
java Main
```

---

## 💡 Sample Output

```
==========================================
       JAVA UPDATE MANAGER - DEMO
==========================================
UpdateManager initialized.
Current installed version: 1.0.0

------------------------------------------
[CHECK] Contacting update server...
[CHECK] Latest version available: 2.1.0
[CHECK] Update AVAILABLE! (1.0.0 -> 2.1.0)

[DOWNLOAD] Starting download of version 2.1.0...
[DOWNLOAD] Progress: 20%
[DOWNLOAD] Progress: 40%
[DOWNLOAD] Progress: 60%
[DOWNLOAD] Progress: 80%
[DOWNLOAD] Progress: 100%
[DOWNLOAD] Download complete.

[INSTALL] Installing version 2.1.0...
[INSTALL] Installation SUCCESSFUL.
[INSTALL] Application updated to version: 2.1.0

==========================================
          UPDATE HISTORY
==========================================
  1. [Tue Apr 28 10:30:00 IST 2026]  1.0.0  -->  2.1.0  |  Status: SUCCESS
==========================================

==========================================
          VERSION STATUS
==========================================
  Currently Installed : 2.1.0
  Total Updates Done  : 1
==========================================
```

---

## 🧱 Class Design

| Class | Role |
|---|---|
| `Version` | Stores and compares semantic version numbers |
| `UpdateRecord` | Immutable log of one update event |
| `UpdateManager` | Orchestrates check → download → install |
| `Main` | Entry point / demo driver |

---

## 🔑 Concepts Used

- Classes & Constructors
- Encapsulation (private fields + getters)
- ArrayList for update history
- Method decomposition
- `Date` for timestamping records
- `Thread.sleep()` to simulate download delay
