package com.backup.io;

import java.io.*;
import com.backup.data.BackupData;

public class VersionManager {

    // Save version
    public void saveVersion(BackupData data, int version) throws Exception {
        String fileName = "backups/backup_" + version + ".dat";

        FileOutputStream file = new FileOutputStream(fileName);
        ObjectOutputStream out = new ObjectOutputStream(file);

        out.writeObject(data);
        out.close();
        file.close();

        System.out.println("Version " + version + " saved");
    }

    // Restore version
    public void restoreVersion(int version) throws Exception {
        String fileName = "backups/backup_" + version + ".dat";

        FileInputStream file = new FileInputStream(fileName);
        ObjectInputStream in = new ObjectInputStream(file);

        BackupData data = (BackupData) in.readObject();

        in.close();
        file.close();

        System.out.println("Restored Version " + version);
        System.out.println("Name: " + data.getName());
        System.out.println("Content: " + data.getContent());
    }
}
