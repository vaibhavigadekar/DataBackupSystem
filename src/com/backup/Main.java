package com.backup;

import com.backup.data.BackupData;
import com.backup.io.FileHandler;
import com.backup.io.CSVHandler;
import com.backup.io.JSONHandler;
import com.backup.compression.Compressor;
import com.backup.io.VersionManager;

public class Main {
    public static void main(String[] args) {
        try {
            // Create data
            BackupData data = new BackupData("Test", "This is backup content");

            // Save binary file
            FileHandler handler = new FileHandler();
            handler.saveData(data);

            // Compress file
            Compressor comp = new Compressor();
            comp.compressFile("backup.dat");

            // Export CSV
            CSVHandler csv = new CSVHandler();
            csv.exportToCSV(data);

            // Export JSON
            JSONHandler json = new JSONHandler();
            json.exportToJSON(data);

            // Version management
            VersionManager vm = new VersionManager();

            // Save versions
            vm.saveVersion(data, 1);

            BackupData data2 = new BackupData("Test2", "Updated content");
            vm.saveVersion(data2, 2);

            // Restore version
            vm.restoreVersion(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}