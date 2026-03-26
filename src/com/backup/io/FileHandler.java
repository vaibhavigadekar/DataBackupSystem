package com.backup.io;

import java.io.*;
import com.backup.data.BackupData;

public class FileHandler {

    public void saveData(BackupData data) throws Exception {
        FileOutputStream file = new FileOutputStream("backup.dat");
        ObjectOutputStream out = new ObjectOutputStream(file);

        out.writeObject(data);
        out.close();
        file.close();

        System.out.println("Data saved successfully");
    }
}