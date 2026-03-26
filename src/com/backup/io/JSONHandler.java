package com.backup.io;

import java.io.FileWriter;
import com.backup.data.BackupData;

public class JSONHandler {

    public void exportToJSON(BackupData data) throws Exception {
        FileWriter writer = new FileWriter("backup.json");

        String json = "{\n" +
                "  \"name\": \"" + data.getName() + "\",\n" +
                "  \"content\": \"" + data.getContent() + "\"\n" +
                "}";

        writer.write(json);
        writer.close();

        System.out.println("JSON file created");
    }
}
