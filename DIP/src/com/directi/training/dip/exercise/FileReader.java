package com.directi.training.dip.exercise;

import java.io.BufferedReader;
import java.io.IOException;

public class FileReader implements Reader{
    private String _filePath;

    public FileReader(String filePath) {
        _filePath = filePath;
    }

    @Override
    public String read() throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new java.io.FileReader(_filePath));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            return content.toString();
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
}
