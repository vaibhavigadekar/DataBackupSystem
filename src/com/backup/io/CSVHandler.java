package com.backup.io;

import java.io.FileWriter;
import com.backup.data.BackupData;

public class CSVHandler {

    public void exportToCSV(BackupData data) throws Exception {
        FileWriter writer = new FileWriter("backup.csv");

        writer.append("Name,Content\n");
        writer.append(data.getName()).append(",");
        writer.append(data.getContent()).append("\n");

        writer.close();

        System.out.println("CSV file created");
    }
}