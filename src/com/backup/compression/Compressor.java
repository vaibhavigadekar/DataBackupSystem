package com.backup.compression;

import java.io.*;
import java.util.zip.GZIPOutputStream;

public class Compressor {

    public void compressFile(String inputFile) throws Exception {
        FileInputStream fis = new FileInputStream(inputFile);
        FileOutputStream fos = new FileOutputStream("backup.gz");
        GZIPOutputStream gzip = new GZIPOutputStream(fos);

        byte[] buffer = new byte[1024];
        int len;

        while ((len = fis.read(buffer)) > 0) {
            gzip.write(buffer, 0, len);
        }

        gzip.close();
        fis.close();

        System.out.println("File compressed successfully");
    }
}