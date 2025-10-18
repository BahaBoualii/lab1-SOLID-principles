package com.directi.training.dip.exercise;

import java.io.BufferedWriter;
import java.io.IOException;

public class FileWriter implements Writer{
    private String _filePath;

    public FileWriter(String filePath) {
        _filePath = filePath;
    }

    @Override
    public void write(String data) throws IOException {
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new java.io.FileWriter(_filePath));
            writer.write(data);
        } finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
}
